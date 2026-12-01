ALTER TABLE filmes
    ADD COLUMN tem_cartaz BOOLEAN NOT NULL DEFAULT FALSE,
    ADD COLUMN tem_banner BOOLEAN NOT NULL DEFAULT FALSE;

CREATE TABLE filme_imagens (
    id UUID PRIMARY KEY,
    filme_id UUID NOT NULL REFERENCES filmes(id) ON DELETE CASCADE,
    tipo VARCHAR(10) NOT NULL CHECK (tipo IN ('cartaz', 'banner')),
    content_type VARCHAR(30) NOT NULL CHECK (content_type IN ('image/jpeg', 'image/png', 'image/webp')),
    tamanho_bytes BIGINT NOT NULL CHECK (tamanho_bytes BETWEEN 1 AND 5242880),
    dados BYTEA NOT NULL,
    atualizado_em TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT uq_filme_imagens_filme_tipo UNIQUE (filme_id, tipo)
);

CREATE INDEX idx_filme_imagens_filme_id ON filme_imagens (filme_id);

-- The API accesses this table through the server-side PostgreSQL connection.
-- Keep Supabase's public Data API roles from reading stored image bytes directly.
ALTER TABLE filme_imagens ENABLE ROW LEVEL SECURITY;
