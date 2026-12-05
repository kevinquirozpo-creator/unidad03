CREATE DATABASE IF NOT EXISTS sistemas;
USE sistemas;

CREATE TABLE IF NOT EXISTS cotizacion (
    idCotizacion  INT          NOT NULL AUTO_INCREMENT,
    numCotizacion VARCHAR(15)  NOT NULL,
    descripcion   VARCHAR(50)  NOT NULL,
    precio        FLOAT        NOT NULL,
    porcentaje    FLOAT        NOT NULL,
    plazos        INT          NOT NULL,
    fecha         DATE         NULL DEFAULT NULL,
    status        INT          NULL DEFAULT NULL,
    PRIMARY KEY (idCotizacion)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4
  COLLATE = utf8mb4_0900_ai_ci;

-- Usuario que usa la aplicacion (CotizacionDb)
CREATE USER IF NOT EXISTS 'cotizacion'@'localhost' IDENTIFIED BY '123456';
GRANT ALL PRIVILEGES ON sistemas.* TO 'cotizacion'@'localhost';
FLUSH PRIVILEGES;
