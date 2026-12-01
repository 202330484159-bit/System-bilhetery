package br.com.cinetickets.filme;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.UUID;

public interface FilmeImagemRepository extends JpaRepository<FilmeImagem, UUID> {
    Optional<FilmeImagem> findByFilmeIdAndTipo(UUID filmeId, String tipo);
}
