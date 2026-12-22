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
