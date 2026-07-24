CREATE DATABASE restaurante;
USE restaurante;

-- Se crea la tabla pedidos
CREATE TABLE pedido(
codigo VARCHAR(10) PRIMARY KEY,
cliente VARCHAR(100) NOT NULL,
platillo VARCHAR(100) NOT NULL,
cantidad INT NOT NULL,
estado VARCHAR(30) NOT NULL,
total DECIMAL(10,2) NOT NULL
);

-- Muestra la tabla
-- SELECT * FROM pedido;
