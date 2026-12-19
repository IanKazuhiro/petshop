CREATE TABLE tutor (
    id          BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    nome        VARCHAR(120) NOT NULL,
    telefone    VARCHAR(20),
    email       VARCHAR(120),
    documento   VARCHAR(20),
    criado_em   TIMESTAMPTZ NOT NULL DEFAULT now()
);

ALTER TABLE tutor ENABLE ROW LEVEL SECURITY;