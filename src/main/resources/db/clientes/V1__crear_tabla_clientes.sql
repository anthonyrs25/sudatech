CREATE TABLE clientes (
                          id       BIGSERIAL PRIMARY KEY,
                          nombre   VARCHAR(100) NOT NULL UNIQUE,
                          telefono VARCHAR(15)
);