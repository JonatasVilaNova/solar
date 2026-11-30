-- Executado a cada inicializacao (spring.sql.init.mode=always).
-- Todos os comandos sao idempotentes: so criam o que ainda nao existe.

CREATE TABLE IF NOT EXISTS cliente (
    id   SERIAL PRIMARY KEY,
    nome VARCHAR(50),
    cpf  VARCHAR(11)
);

ALTER TABLE cliente ADD COLUMN IF NOT EXISTS email    VARCHAR(100);
ALTER TABLE cliente ADD COLUMN IF NOT EXISTS telefone VARCHAR(20);
ALTER TABLE cliente ADD COLUMN IF NOT EXISTS cidade   VARCHAR(60);

CREATE TABLE IF NOT EXISTS simulacao (
    id               SERIAL PRIMARY KEY,
    cliente_id       INTEGER NOT NULL REFERENCES cliente(id) ON DELETE CASCADE,
    tipo_sistema     VARCHAR(20) NOT NULL,
    consumo_mensal   DOUBLE PRECISION NOT NULL,
    tarifa           DOUBLE PRECISION NOT NULL,
    irradiacao       DOUBLE PRECISION NOT NULL,
    potencia_painel  INTEGER NOT NULL,
    qtd_paineis      INTEGER,
    potencia_kwp     DOUBLE PRECISION,
    geracao_mensal   DOUBLE PRECISION,
    custo_estimado   DOUBLE PRECISION,
    economia_mensal  DOUBLE PRECISION,
    payback_anos     DOUBLE PRECISION,
    criada_em        TIMESTAMP DEFAULT NOW()
);
