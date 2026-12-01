CREATE TABLE merchants (
                           id           UUID PRIMARY KEY,
                           name         VARCHAR(100) NOT NULL,
                           api_key_hash VARCHAR(64)  NOT NULL UNIQUE,
                           created_at   TIMESTAMPTZ  NOT NULL DEFAULT now()
);

CREATE TABLE payments (
                          id          UUID PRIMARY KEY,
                          merchant_id UUID        NOT NULL REFERENCES merchants (id),
                          amount      BIGINT      NOT NULL CHECK (amount > 0),
                          currency    VARCHAR(3)  NOT NULL,
                          status      VARCHAR(20) NOT NULL,
                          version     BIGINT      NOT NULL DEFAULT 0,
                          created_at  TIMESTAMPTZ NOT NULL DEFAULT now()
);

INSERT INTO merchants (id, name, api_key_hash)
VALUES ('00000000-0000-0000-0000-000000000001', 'Tienda de prueba', 'pendiente');