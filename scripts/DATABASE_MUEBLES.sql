DROP DATABASE IF EXISTS Muebleria; -- ANNADIDO IF EXISTS PARA EVITAR ERROR SI LA BASE DE DATOS NO EXISTE

CREATE DATABASE Muebleria;

USE Muebleria;

DROP TABLE IF EXISTS Mueble; -- ANNADIDO IF EXISTS PARA EVITAR ERROR SI LA TABLA NO EXISTE
DROP TABLE IF EXISTS Tipo; -- ANNADIDO IF EXISTS PARA EVITAR ERROR SI LA TABLA NO EXISTE
DROP TABLE IF EXISTS Proveedor; -- ANNADIDO IF EXISTS PARA EVITAR ERROR SI LA TABLA NO EXISTE

CREATE TABLE Mueble (
    idMueble       VARCHAR(10)    PRIMARY KEY, -- VARCHAR2 A VARCHAR
    nombreMueble   VARCHAR(50)    NOT NULL, -- VARCHAR2 A VARCHAR
    stock          INT(3)         NOT NULL,
    idProveedor    INT(3)         NOT NULL,
    material       VARCHAR(50), -- VARCHAR2 A VARCHAR Y ANNADIDO RANGO DE VALORES (DABA ERROR)
    forma          VARCHAR(50), -- VARCHAR2 A VARCHAR Y ANNADIDO RANGO DE VALORES (DABA ERROR)
    ruedas         BOOLEAN,
    repisas        INT,
    puertas        BOOLEAN,
    plazas         INT,
    reclinable     BOOLEAN,
    id_tipo        INT NOT NULL -- ANNADIDO NOT NULL
);

CREATE TABLE Tipo (
    id INT PRIMARY KEY AUTO_INCREMENT,
    nombre VARCHAR(20) NOT NULL
);

CREATE TABLE Proveedor (
    id INT PRIMARY KEY,
    nombre VARCHAR(20) NOT NULL, -- VARCHAR2 A VARCHAR
    telefono INT NOT NULL
);


ALTER TABLE Mueble ADD CONSTRAINT fk_mueble_tipo FOREIGN KEY (id_tipo) REFERENCES tipo(id);
ALTER TABLE Mueble ADD CONSTRAINT fk_mueble_proveedor FOREIGN KEY (idProveedor) REFERENCES Proveedor(id); -- REFERENCIABA A PROVEEDOR(TIPO)

insert into tipo (nombre) VALUES ("Mesa");
insert into tipo (nombre) VALUES ("Biblioteca");
insert into tipo (nombre) VALUES ("Sofa");

insert into Proveedor (id,nombre,telefono) VALUES  
(100,"Sofas S.A.", 99555555),
(101,"Maderas C&S", 12345678);

insert into Mueble VALUES -- QUITADO EL * INNECESARIO
("S1","Sofa basico", 100,100, NULL,NULL,NULL,NULL,NULL,2,FALSE,3),
("M1","Mesa basica", 45,101,"Vidrio","Cuadrada",FALSE,NULL,NULL,NULL,NULL,1),
("B1","Biblioteca basica",63,101,"Madera",NULL,NULL,4,TRUE,NULL,NULL,2);
