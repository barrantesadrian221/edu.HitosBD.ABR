-- CREATE DATABASE hitosdb
-- USE hitosbd
-- 1. Usuarios y Logins (Hito 1)
CREATE TABLE usuarios (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(50) NOT NULL,
    rol VARCHAR(20) DEFAULT 'usuario'
);

CREATE TABLE logins (
    id INT AUTO_INCREMENT PRIMARY KEY,
    usuario VARCHAR(50),
    fecha_acceso VARCHAR(100)
);

-- 2. Empleados (Hito 2)
CREATE TABLE empleados (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100),
    departamento VARCHAR(100)
);

-- 3. Productos (Hito 3)
-- aunque luego se desglose por almacenes en el Hito 4.
CREATE TABLE productos (
    id_producto INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    precio DECIMAL(10, 2) NOT NULL,
    stock INT DEFAULT 0 -- Necesaria para tu pestaña de 'Añadir Producto'
);

-- 4. Almacenes e Inventario (Hito 4)
CREATE TABLE almacenes (
    id_almacen INT AUTO_INCREMENT PRIMARY KEY,
    nombre_almacen VARCHAR(100) NOT NULL,
    pais VARCHAR(50) NOT NULL
);

CREATE TABLE inventario (
    id_producto INT,
    id_almacen INT,
    cantidad INT DEFAULT 0,
    PRIMARY KEY (id_producto, id_almacen),
    FOREIGN KEY (id_producto) REFERENCES productos(id_producto),
    FOREIGN KEY (id_almacen) REFERENCES almacenes(id_almacen) 
);

-- -----------------------------
-- DATOS DE PRUEBA ACTUALIZADOS
-- -----------------------------

-- Usuarios
INSERT INTO usuarios (nombre, password, rol) VALUES ('admin', '1234', 'admin'), ('pepe', '5678', 'usuario');

-- Empleados (Hito 2: Listará los 10 primeros por nombre)
INSERT INTO empleados (nombre, departamento) VALUES 
('Adrian', 'IT'), ('Beatriz', 'Ventas'), ('Carlos', 'RRHH'), ('Diana', 'IT'), 
('Elena', 'Marketing'), ('Fernando', 'Ventas'), ('Gema', 'IT'), ('Hugo', 'RRHH'), 
('Ivan', 'Marketing'), ('Julia', 'Ventas'), ('Kevin', 'IT');

-- Productos (Hito 3)
INSERT INTO productos (nombre, precio, stock) VALUES 
('Laptop', 800, 50), ('Raton', 20, 100), ('ps5', 400, 20), 
('horno', 120, 10), ('microondas', 200, 15), ('pokemons', 40, 500), 
('mysteryBox', 1001, 5);

-- Almacenes (Hito 4)
INSERT INTO almacenes (nombre_almacen, pais) VALUES 
('Madrid-Centro', 'España'), ('Barcelona-Puerto', 'España'),
('Paris-Nord', 'Francia'), ('Lyon-Main', 'Francia'),
('Lisboa-Alcantara', 'Portugal'), ('Almacen-Vacio', 'España');

-- Inventario (Relación Stock-País)
INSERT INTO inventario VALUES (1, 1, 50), (1, 3, 30), (2, 1, 100);