package br.com.cinetickets.filme;

import org.springframework.http.CacheControl;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.UUID;
import java.util.concurrent.TimeUnit;

@RestController
@RequestMapping("/api/filmes")
public class FilmeImagemController {
    private final FilmeImagemService service;

    public FilmeImagemController(FilmeImagemService service) {
        this.service = service;
    }

    @PutMapping(value = "/{id}/imagens/{tipo}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void enviar(@PathVariable UUID id, @PathVariable String tipo,
                       @RequestPart("arquivo") MultipartFile arquivo) {
        service.salvar(id, tipo, arquivo);
    }

    @GetMapping("/{id}/imagens/{tipo}")
    public ResponseEntity<byte[]> obter(@PathVariable UUID id, @PathVariable String tipo) {
        FilmeImagem imagem = service.buscar(id, tipo);
        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(imagem.getContentType()))
                .cacheControl(CacheControl.maxAge(1, TimeUnit.HOURS).cachePublic())
                .header(HttpHeaders.X_CONTENT_TYPE_OPTIONS, "nosniff")
                .body(imagem.getDados());
    }
}
