DROP DATABASE IF EXISTS Muebleria;

CREATE DATABASE Muebleria;

USE Muebleria;

DROP TABLE IF EXISTS Mueble;
DROP TABLE IF EXISTS Tipo;
DROP TABLE IF EXISTS Proveedor;

CREATE TABLE Mueble (
    numSecuencia       INT            AUTO_INCREMENT UNIQUE,
    idMueble           VARCHAR(10)    PRIMARY KEY,
    nombreMueble       VARCHAR(50)    NOT NULL,
    stock              INT(3)         NOT NULL,
    FK_idProveedor     INT(3)         NOT NULL,
    FK_idTipo          INT(1)         NOT NULL,
    material           VARCHAR(50),
    forma              VARCHAR(50),
    ruedas             BOOLEAN,
    repisas            INT(2),
    puertas            BOOLEAN,
    plazas             INT(1),
    reclinable         BOOLEAN
);

DELIMITER //
CREATE TRIGGER before_insert_mueble
    BEFORE INSERT ON mueble
    FOR EACH ROW
BEGIN
    DECLARE siguiente_id INT;

    SELECT AUTO_INCREMENT INTO siguiente_id
    FROM information_schema.TABLES
    WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = 'mueble';

    -- Genera MUE- seguido de 4 dígitos (ej. MUE-0001)
    SET NEW.idMueble = CONCAT('MUE-', LPAD(siguiente_id, 4, '0'));
END//
DELIMITER ;

CREATE TABLE Tipo (
    idTipo INT PRIMARY KEY AUTO_INCREMENT,
    nombreTipo VARCHAR(20) NOT NULL
);

CREATE TABLE Proveedor (
    idProveedor INT PRIMARY KEY AUTO_INCREMENT,
    nombreProveedor VARCHAR(20) NOT NULL,
    telefono INT NOT NULL
)AUTO_INCREMENT = 100;


ALTER TABLE Mueble ADD CONSTRAINT FK_mueble_tipo FOREIGN KEY (FK_idTipo) REFERENCES tipo(idTipo);
ALTER TABLE Mueble ADD CONSTRAINT FK_mueble_proveedor FOREIGN KEY (FK_idProveedor) REFERENCES Proveedor(idProveedor);

insert into tipo (nombreTipo) VALUES ("Mesa");
insert into tipo (nombreTipo) VALUES ("Biblioteca");
insert into tipo (nombreTipo) VALUES ("Sofa");

insert into Proveedor (nombreProveedor,telefono) VALUES ("Sofas S.A.", 99555555);
insert into Proveedor (nombreProveedor,telefono) VALUES("Maderas C&S", 12345678);


insert into Mueble (nombreMueble, stock, FK_idProveedor, FK_idTipo, material, forma, ruedas, repisas, puertas, plazas, reclinable) VALUES("Sofa basico",100,100,3,NULL,NULL,NULL,NULL,NULL,2,FALSE);
insert into Mueble (nombreMueble, stock, FK_idProveedor, FK_idTipo, material, forma, ruedas, repisas, puertas, plazas, reclinable) VALUES("Mesa basica",45,101,1,"Vidrio","Cuadrada",FALSE,NULL,NULL,NULL,NULL);
insert into Mueble (nombreMueble, stock, FK_idProveedor, FK_idTipo, material, forma, ruedas, repisas, puertas, plazas, reclinable) VALUES("Biblioteca basica",63,101,2,"Madera",NULL,NULL,4,TRUE,NULL,NULL);
