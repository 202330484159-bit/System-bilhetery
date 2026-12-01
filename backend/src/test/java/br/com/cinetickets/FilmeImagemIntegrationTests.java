package br.com.cinetickets;

import br.com.cinetickets.filme.Filme;
import br.com.cinetickets.filme.FilmeRepository;
import br.com.cinetickets.usuario.Usuario;
import br.com.cinetickets.usuario.UsuarioRepository;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import java.util.Base64;
import java.util.Map;
import java.util.UUID;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.multipart;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class FilmeImagemIntegrationTests {
    @Autowired private MockMvc mockMvc;
    @Autowired private ObjectMapper objectMapper;
    @Autowired private FilmeRepository filmes;
    @Autowired private UsuarioRepository usuarios;
    @Autowired private PasswordEncoder passwordEncoder;

    @Test
    void administradorEnviaCartazEImagemFicaPublicamenteDisponivel() throws Exception {
        Filme filme = criarFilme();
        String token = criarAdminEObterToken();
        byte[] png = Base64.getDecoder().decode(
                "iVBORw0KGgoAAAANSUhEUgAAAAEAAAABCAQAAAC1HAwCAAAAC0lEQVR42mP8/x8AAwMCAO+/Kx8AAAAASUVORK5CYII=");
        MockMultipartFile arquivo = new MockMultipartFile("arquivo", "cartaz.png", "image/png", png);

        mockMvc.perform(multipart("/api/filmes/{id}/imagens/cartaz", filme.getId())
                        .file(arquivo)
                        .header("Authorization", "Bearer " + token)
                        .with(request -> { request.setMethod("PUT"); return request; }))
                .andExpect(status().isNoContent());

        mockMvc.perform(get("/api/filmes/{id}/imagens/cartaz", filme.getId()))
                .andExpect(status().isOk())
                .andExpect(content().contentType("image/png"))
                .andExpect(content().bytes(png));

        mockMvc.perform(get("/api/filmes/{id}", filme.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.cartazUrl").value("/api/filmes/" + filme.getId() + "/imagens/cartaz"));
    }

    @Test
    void uploadDeImagemSemAutenticacaoEhBloqueado() throws Exception {
        Filme filme = criarFilme();
        MockMultipartFile arquivo = new MockMultipartFile("arquivo", "cartaz.png", "image/png",
                Base64.getDecoder().decode(
                        "iVBORw0KGgoAAAANSUhEUgAAAAEAAAABCAQAAAC1HAwCAAAAC0lEQVR42mP8/x8AAwMCAO+/Kx8AAAAASUVORK5CYII="));

        mockMvc.perform(multipart("/api/filmes/{id}/imagens/cartaz", filme.getId())
                        .file(arquivo)
                        .with(request -> { request.setMethod("PUT"); return request; }))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void arquivoQueNaoEhImagemEhRejeitado() throws Exception {
        Filme filme = criarFilme();
        String token = criarAdminEObterToken();
        MockMultipartFile arquivo = new MockMultipartFile("arquivo", "arquivo.txt", "text/plain",
                "nao e uma imagem".getBytes());

        mockMvc.perform(multipart("/api/filmes/{id}/imagens/banner", filme.getId())
                        .file(arquivo)
                        .header("Authorization", "Bearer " + token)
                        .with(request -> { request.setMethod("PUT"); return request; }))
                .andExpect(status().isBadRequest());
    }

    private Filme criarFilme() {
        return filmes.save(new Filme("Filme imagem " + UUID.randomUUID(), "Drama", 100,
                "12 anos", "Filme utilizado nos testes de upload de imagem."));
    }

    private String criarAdminEObterToken() throws Exception {
        String email = "admin-imagem-" + UUID.randomUUID() + "@cinetickets.local";
        String senha = "SenhaDeTesteSegura123!";
        usuarios.save(new Usuario(email, passwordEncoder.encode(senha), "ADMIN"));
        MvcResult result = mockMvc.perform(post("/api/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(Map.of("email", email, "senha", senha))))
                .andExpect(status().isOk()).andReturn();
        JsonNode body = objectMapper.readTree(result.getResponse().getContentAsString());
        return body.get("token").asText();
    }
}
