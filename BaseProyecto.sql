CREATE DATABASE Modaisa;

USE Modaisa;

CREATE TABLE Usuario(
	idUsuario int primary key auto_increment,
    usuario varchar(45),
    password varchar(45)
);
SELECT * FROM Usuario;

INSERT INTO Usuario (usuario,password) VALUES
('Sebsgm','Johan2329*');

CREATE TABLE Modelo(
	idModelo int primary key auto_increment,
    Nombre_modelo varchar(60) NOT NULL
);

CREATE TABLE Suela(
	idSuela int primary key auto_increment,
    Nombresuela varchar(50),
    Cantidad int NOT NULL,
    Color varchar(50) NOT NULL,
    Precio bigint NOT NULL,
    Talla int NOT NULL,
    idModelo int NOT NULL,
    foreign key (idModelo) references Modelo(idModelo)
);

CREATE TABLE Trabajador(
	idTrabajador int primary key auto_increment,
    NombreTrabajador varchar(50) NOT NULL,
    ApellidoTrabajador varchar(50) NOT NULL,
    Cedula bigint NOT NULL,
    Telefono bigint NOT NULL,
    fecha_contratacion date NOT NULL
);

CREATE TABLE Cliente (
	idCliente int primary key auto_increment,
    NombreCliente varchar(50) NOT NULL,
    ApellidoCliente varchar(50) NOT NULL,
    Cedula bigint not null,
    Telefono bigint,
    Mail varchar(100)
);

CREATE TABLE Ventas(
	idVentas int primary key auto_increment,
    idSuela int,
    idTrabajador int ,
    idCliente int,
    Fecha_Venta date NOT NULL,
    CantidadVendida int NOT NULL,
    Total_Venta int NOT NULL,
    foreign key(idSuela) references Suela(idSuela),
    foreign key(idTrabajador) references Trabajador(idTrabajador),
    foreign key(idCliente) references Cliente(idCliente)
);


-- Vista para la suela más vendida
CREATE OR REPLACE VIEW SuelaMasVendida AS
SELECT  s.idSuela,s.Nombresuela,  SUM(v.CantidadVendida) AS TotalCantidadVendida,  m.Nombre_modelo
FROM  Suela s
INNER JOIN Ventas v ON s.idSuela = v.idSuela
INNER JOIN Modelo m ON s.idModelo = m.idModelo
GROUP BY s.idSuela, s.Nombresuela, m.Nombre_modelo
ORDER BY TotalCantidadVendida DESC;



-- Vista para ver al cliente que mas compro
CREATE OR REPLACE VIEW ClienteMasComprador AS
SELECT c.idCliente, CONCAT(c.NombreCliente, ' ', c.ApellidoCliente) AS NombreCompleto, SUM(v.Total_Venta) AS TotalComprado
FROM Cliente c
INNER JOIN Ventas v ON c.idCliente = v.idCliente
GROUP BY c.idCliente, c.NombreCliente, c.ApellidoCliente
ORDER BY TotalComprado DESC;




-- Crear una vista para el trabajador con más ventas
CREATE VIEW TrabajadorMasVentas AS
SELECT t.idTrabajador, t.cedula, CONCAT(t.NombreTrabajador, ' ', t.ApellidoTrabajador) AS NombreCompleto,
    (SELECT COUNT(*) 
     FROM Ventas v 
     WHERE v.idTrabajador = t.idTrabajador) AS CantidadVentas
	 FROM Trabajador t
	 WHERE t.idTrabajador = (
        SELECT v.idTrabajador
        FROM Ventas v
        GROUP BY v.idTrabajador
        ORDER BY COUNT(*) DESC
        LIMIT 1);   





-- Clientes que han comprado al menos mas de tres veces
CREATE VIEW ClientesFrecuentes AS
	SELECT c.idCliente, CONCAT(c.NombreCliente, ' ', c.ApellidoCliente) AS NombreCompleto, COUNT(v.idVentas) AS CantidadCompras
	FROM Cliente c
	INNER JOIN Ventas v ON c.idCliente = v.idCliente
	GROUP BY c.idCliente, c.NombreCliente, c.ApellidoCliente
	HAVING  COUNT(v.idVentas) >= 3;





-- Crear una vista para los trabajadores y su comparación con el promedio de ventas
CREATE VIEW TrabajadoresComparacionPromedio AS
SELECT t.idTrabajador, CONCAT(t.NombreTrabajador, ' ', t.ApellidoTrabajador) AS NombreCompleto, SUM(v.Total_Venta) AS TotalVentas,
    CASE 
        WHEN SUM(v.Total_Venta) > (SELECT AVG(Total_Venta) FROM Ventas) THEN 'Cumple'
        ELSE 'No Cumple'
    END AS Cumplimiento
FROM Trabajador t
INNER JOIN Ventas v ON t.idTrabajador = v.idTrabajador
GROUP BY t.idTrabajador, t.NombreTrabajador, t.ApellidoTrabajador
ORDER BY TotalVentas DESC;
