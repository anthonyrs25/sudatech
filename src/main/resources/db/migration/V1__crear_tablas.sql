CREATE TABLE productos (
                           id          BIGSERIAL PRIMARY KEY,
                           nombre      VARCHAR(100) NOT NULL UNIQUE,
                           descripcion VARCHAR(255),
                           stock       INTEGER      NOT NULL CHECK (stock >= 0)
);

CREATE TABLE pedidos (
                         id                  BIGSERIAL PRIMARY KEY,
                         nombre_cliente      VARCHAR(100) NOT NULL,
                         productos           TEXT         NOT NULL,
                         estado              VARCHAR(20)  NOT NULL CHECK (estado IN ('PENDIENTE', 'ENVIADO', 'RECIBIDO')),
                         codigo_verificacion VARCHAR(6)
);