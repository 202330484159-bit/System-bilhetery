package br.com.cinetickets.filme;

import br.com.cinetickets.shared.RecursoNaoEncontradoException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.io.IOException;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;

@Service
@Transactional
public class FilmeImagemService {
    public static final long MAX_IMAGE_SIZE = 5L * 1024 * 1024;
    private static final Set<String> ALLOWED_CONTENT_TYPES = Set.of("image/jpeg", "image/png", "image/webp");

    private final FilmeRepository filmes;
    private final FilmeImagemRepository imagens;

    public FilmeImagemService(FilmeRepository filmes, FilmeImagemRepository imagens) {
        this.filmes = filmes;
        this.imagens = imagens;
    }

    public void salvar(UUID filmeId, String tipoInformado, MultipartFile arquivo) {
        Filme filme = filmes.findById(filmeId)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Filme não encontrado: " + filmeId));
        String tipo = normalizarTipo(tipoInformado);

        if (arquivo == null || arquivo.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Selecione um arquivo de imagem.");
        }
        if (arquivo.getSize() > MAX_IMAGE_SIZE) {
            throw new ResponseStatusException(HttpStatus.PAYLOAD_TOO_LARGE, "A imagem deve ter no máximo 5 MB.");
        }

        String contentType = arquivo.getContentType() == null
                ? "" : arquivo.getContentType().toLowerCase(Locale.ROOT);
        if (!ALLOWED_CONTENT_TYPES.contains(contentType)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Formato inválido. Envie JPG, PNG ou WebP.");
        }

        final byte[] dados;
        try {
            dados = arquivo.getBytes();
        } catch (IOException exception) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Não foi possível ler o arquivo enviado.");
        }
        if (!assinaturaValida(contentType, dados)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "O conteúdo do arquivo não corresponde ao formato da imagem.");
        }

        FilmeImagem imagem = imagens.findByFilmeIdAndTipo(filmeId, tipo)
                .orElseGet(() -> new FilmeImagem(filmeId, tipo, contentType, dados));
        imagem.atualizar(contentType, dados);
        imagens.save(imagem);
        filme.marcarImagem(tipo);
        filmes.save(filme);
    }

    public void remover(UUID filmeId, String tipoInformado) {
        Filme filme = filmes.findById(filmeId)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Filme não encontrado: " + filmeId));
        String tipo = normalizarTipo(tipoInformado);
        FilmeImagem imagem = imagens.findByFilmeIdAndTipo(filmeId, tipo)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Imagem não encontrada para este filme."));
        imagens.delete(imagem);
        filme.removerImagem(tipo);
        filmes.save(filme);
    }

    @Transactional(readOnly = true)
    public FilmeImagem buscar(UUID filmeId, String tipoInformado) {
        String tipo = normalizarTipo(tipoInformado);
        if (!filmes.existsById(filmeId)) {
            throw new RecursoNaoEncontradoException("Filme não encontrado: " + filmeId);
        }
        return imagens.findByFilmeIdAndTipo(filmeId, tipo)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Imagem não encontrada para este filme."));
    }

    private String normalizarTipo(String tipo) {
        String normalizado = tipo == null ? "" : tipo.toLowerCase(Locale.ROOT);
        if (!normalizado.equals("cartaz") && !normalizado.equals("banner")) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Tipo de imagem inválido. Use cartaz ou banner.");
        }
        return normalizado;
    }

    private boolean assinaturaValida(String contentType, byte[] dados) {
        if (dados.length < 12) return false;
        return switch (contentType) {
            case "image/jpeg" -> (dados[0] & 0xFF) == 0xFF
                    && (dados[1] & 0xFF) == 0xD8 && (dados[2] & 0xFF) == 0xFF;
            case "image/png" -> (dados[0] & 0xFF) == 0x89 && dados[1] == 0x50
                    && dados[2] == 0x4E && dados[3] == 0x47
                    && dados[4] == 0x0D && dados[5] == 0x0A
                    && dados[6] == 0x1A && dados[7] == 0x0A;
            case "image/webp" -> dados[0] == 'R' && dados[1] == 'I'
                    && dados[2] == 'F' && dados[3] == 'F'
                    && dados[8] == 'W' && dados[9] == 'E'
                    && dados[10] == 'B' && dados[11] == 'P';
            default -> false;
        };
    }
}
