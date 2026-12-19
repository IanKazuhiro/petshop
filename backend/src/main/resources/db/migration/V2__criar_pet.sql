CREATE TABLE pet (
    id           BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    tutor_id     BIGINT       NOT NULL REFERENCES tutor (id),
    nome         VARCHAR(50)  NOT NULL,
    especie      VARCHAR(30)  NOT NULL,
    raca         VARCHAR(60),
    porte        VARCHAR(10)  NOT NULL CHECK (porte IN ('PEQUENO', 'MEDIO', 'GRANDE')),
    peso_kg      NUMERIC(5,2) CHECK (peso_kg > 0),
    observacoes  TEXT,
    criado_em    TIMESTAMPTZ  NOT NULL DEFAULT now()
);

CREATE INDEX idx_pet_tutor_id ON pet (tutor_id);

ALTER TABLE pet ENABLE ROW LEVEL SECURITY;