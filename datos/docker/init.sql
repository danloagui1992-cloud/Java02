USE gestiongpsdb;

CREATE TABLE cliente (
    cedula VARCHAR(10) PRIMARY KEY,
    nombre VARCHAR(60) NOT NULL,
    apellido VARCHAR(60) NOT NULL,
    telefono VARCHAR(10) NOT NULL,
    email VARCHAR(120) NOT NULL
);

CREATE TABLE vehiculo (
    placa VARCHAR(15) PRIMARY KEY,
    marca VARCHAR(50) NOT NULL,
    modelo VARCHAR(50) NOT NULL,
    anio INT NOT NULL,
    color VARCHAR(30) NOT NULL,
    cedulaCliente VARCHAR(10) NOT NULL,
    FOREIGN KEY (cedulaCliente) REFERENCES cliente(cedula)
);

INSERT INTO cliente (cedula, nombre, apellido, telefono, email) VALUES ('0700000001', 'Daniel', 'Aguilar', '0900000001', 'daniel@example.com');
INSERT INTO cliente (cedula, nombre, apellido, telefono, email) VALUES ('0700000002', 'Carlos', 'Lopez', '0900000002', 'carlos@example.com');
INSERT INTO cliente (cedula, nombre, apellido, telefono, email) VALUES ('0700000003', 'Maria', 'Torres', '0900000003', 'maria@example.com');
INSERT INTO cliente (cedula, nombre, apellido, telefono, email) VALUES ('0700000004', 'Andres', 'Mendoza', '0900000004', 'andres@example.com');
INSERT INTO cliente (cedula, nombre, apellido, telefono, email) VALUES ('0700000005', 'Ana', 'Castro', '0900000005', 'ana@example.com');

INSERT INTO vehiculo (placa, marca, modelo, anio, color, cedulaCliente) VALUES ('PBA-1234', 'Toyota', 'Hilux', 2024, 'Blanco', '0700000001');
INSERT INTO vehiculo (placa, marca, modelo, anio, color, cedulaCliente) VALUES ('GBA-5678', 'Chevrolet', 'D-Max', 2023, 'Gris', '0700000002');
INSERT INTO vehiculo (placa, marca, modelo, anio, color, cedulaCliente) VALUES ('OBA-9012', 'Kia', 'Sportage', 2022, 'Negro', '0700000001');
INSERT INTO vehiculo (placa, marca, modelo, anio, color, cedulaCliente) VALUES ('PBC-3456', 'Hyundai', 'Tucson', 2025, 'Azul', '0700000004');
INSERT INTO vehiculo (placa, marca, modelo, anio, color, cedulaCliente) VALUES ('GBC-7890', 'Nissan', 'Frontier', 2024, 'Rojo', '0700000005');


USE gestiongpsdb;

CREATE TABLE IF NOT EXISTS equipogps (
    imei VARCHAR(15) PRIMARY KEY,
    marca VARCHAR(50) NOT NULL,
    modelo VARCHAR(50) NOT NULL,
    precio DECIMAL(10,2) NOT NULL,
    estado VARCHAR(30) NOT NULL
);

INSERT IGNORE INTO equipogps (imei, marca, modelo, precio, estado) VALUES ('860000000000001', 'Queclink', 'GV300', 95.00, 'Disponible');
INSERT IGNORE INTO equipogps (imei, marca, modelo, precio, estado) VALUES ('860000000000002', 'Teltonika', 'FMB920', 85.50, 'Disponible');
INSERT IGNORE INTO equipogps (imei, marca, modelo, precio, estado) VALUES ('860000000000003', 'Ruptela', 'Trace5', 120.00, 'Instalado');
INSERT IGNORE INTO equipogps (imei, marca, modelo, precio, estado) VALUES ('860000000000004', 'Queclink', 'GV55', 79.99, 'Disponible');
INSERT IGNORE INTO equipogps (imei, marca, modelo, precio, estado) VALUES ('860000000000005', 'Teltonika', 'FMC130', 110.00, 'Inactivo');
