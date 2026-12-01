package br.com.cinetickets.filme;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "filme_imagens",
        uniqueConstraints = @UniqueConstraint(name = "uq_filme_imagens_filme_tipo", columnNames = {"filme_id", "tipo"}))
public class FilmeImagem {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "filme_id", nullable = false)
    private UUID filmeId;

    @Column(nullable = false, length = 10)
    private String tipo;

    @Column(name = "content_type", nullable = false, length = 30)
    private String contentType;

    @Column(name = "tamanho_bytes", nullable = false)
    private long tamanhoBytes;

    @Column(name = "dados", nullable = false, columnDefinition = "bytea")
    private byte[] dados;

    @Column(name = "atualizado_em", nullable = false)
    private Instant atualizadoEm = Instant.now();

    protected FilmeImagem() {}

    public FilmeImagem(UUID filmeId, String tipo, String contentType, byte[] dados) {
        this.filmeId = filmeId;
        atualizar(contentType, dados);
        this.tipo = tipo;
    }

    public void atualizar(String contentType, byte[] dados) {
        this.contentType = contentType;
        this.dados = dados;
        this.tamanhoBytes = dados.length;
        this.atualizadoEm = Instant.now();
    }

    public UUID getId() { return id; }
    public UUID getFilmeId() { return filmeId; }
    public String getTipo() { return tipo; }
    public String getContentType() { return contentType; }
    public long getTamanhoBytes() { return tamanhoBytes; }
    public byte[] getDados() { return dados; }
    public Instant getAtualizadoEm() { return atualizadoEm; }
}
