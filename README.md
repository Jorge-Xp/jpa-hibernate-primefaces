CREATE TABLE usuario (
    id_usuario BIGINT IDENTITY(1,1) NOT NULL,
    username VARCHAR(50) NOT NULL,
    password VARCHAR(255) NOT NULL,
    email VARCHAR(100) NULL,
    activo BIT NOT NULL,

    CONSTRAINT PK_usuario PRIMARY KEY (id_usuario),
    CONSTRAINT UQ_usuario_username UNIQUE (username)
);


---------------------------------------------


CREATE TABLE empleado (
    id_empleado BIGINT IDENTITY(1,1) NOT NULL,
    nombre VARCHAR(50) NOT NULL,
    apellido VARCHAR(50) NOT NULL,
    cargo VARCHAR(80) NULL,
    salario DECIMAL(12,2) NULL,
    fecha_ingreso DATE NULL,
    id_usuario BIGINT NULL,

    CONSTRAINT PK_empleado 
        PRIMARY KEY (id_empleado),

    CONSTRAINT FK_empleado_usuario
        FOREIGN KEY (id_usuario)
        REFERENCES usuario(id_usuario),

    CONSTRAINT UQ_empleado_usuario
        UNIQUE (id_usuario)
);

---------------------------------------------------


SELECT 
    Ob.name AS TablaHija,
    Fk.name AS NombreConstraint
FROM sys.foreign_key_columns Fc
INNER JOIN sys.foreign_keys Fk ON Fc.constraint_object_id = Fk.object_id
INNER JOIN sys.objects Ob ON Fk.parent_object_id = Ob.object_id
WHERE Fc.referenced_object_id = OBJECT_ID('usuario');

---------------------------------------------------

CREATE TABLE [dbo].[empleado](
	[id_empleado] [bigint] IDENTITY(1,1) NOT NULL,
	[nombre] [varchar](50) NOT NULL,
	[apellido] [varchar](50) NOT NULL,
	[cargo] [varchar](80) NULL,
	[salario] [decimal](12, 2) NULL,
	[fecha_ingreso] [date] NULL,
	[id_usuario] [bigint] NULL)
 CONSTRAINT [PK_empleado] PRIMARY KEY CLUSTERED 

CREATE TABLE usuario(
	id_usuario BIGINT IDENTITY(1,1) NOT NULL,
	username VARCHAR(50) NOT NULL,
	password VARCHAR(255) NOT NULL,
	email VARCHAR(100) NOT NULL,
	activo BIT NOT NULL,
	CONSTRAINT PK_PRIMARY_KEY_USUARIO PRIMARY KEY(id_usuario)
	)

CREATE TABLE areaPermisos(
	PK_permiso_id BIGINT NOT NULL IDENTITY,
	nombre_area VARCHAR(20) NOT NULL,
	usuario_permisos_id BIGINT NOT NULL,
	icono VARCHAR(20) NOT NULL,
	ruta VARCHAR(100) NOT NULL,
	CONSTRAINT PK_PRIMARY_KEY_AREAPERMISOS PRIMARY KEY(PK_permiso_id),
	CONSTRAINT FK_areaPermisos_usuario FOREIGN KEY (usuario_permisos_id) REFERENCES usuario(id_usuario)
	);

CREATE TABLE permisosRecursos(
	PK_permisos_id INT NOT NULL,
	crear BIT,
	modificar BIT,
	leer BIT,
	eliminar BIT,
	id_area_recursos INT NOT NULL,
	CONSTRAINT PK_PRIMARY_KEY_PERMISOSRECURSOS PRIMARY KEY(PK_permisos_id),
	CONSTRAINT FK_AREA_RECURSOS FOREIGN KEY (id_area_recursos) REFERENCES areaRecursos(id_area_recursos) 
)

CREATE TABLE areaRecursos(
	id_area_recursos INT IDENTITY(1,1) NOT NULL,
	nombre_area VARCHAR (50) NOT NULL,
	id_area_permisos BIGINT NOT NULL,
	CONSTRAINT PK_PRIMARY_KEY_ID_AREA_RECURSOS PRIMARY KEY(id_area_recursos),
	CONSTRAINT FK_AREA_PERMISOS FOREIGN KEY(id_area_permisos) REFERENCES areaPermisos(PK_permiso_id)
)

ALTER TABLE areaRecursos 
ADD ruta VARCHAR(100)

ALTER TABLE areaRecursos 
ALTER COLUMN ruta VARCHAR(100) NOT NULL

UPDATE areaRecursos SET ruta = '/lista_usuarios/index.xhtml' WHERE id_area_recursos = 1
UPDATE areaRecursos SET ruta = '/gestion_usuarios/index.xhtml' WHERE id_area_recursos = 2
UPDATE areaRecursos SET ruta = '/lista_empleados/index.xhtml' WHERE id_area_recursos = 3
UPDATE areaRecursos SET ruta = '/gestion_empleado/index.xhtml' WHERE id_area_recursos = 4
UPDATE areaRecursos SET ruta = '/graficas_empleado/index.xhtml' WHERE id_area_recursos = 5

INSERT INTO areaRecursos(nombre_area,id_area_permisos) VALUES 
('Lista de usuarios',1)
INSERT INTO areaRecursos(nombre_area,id_area_permisos) VALUES 
('Gestion usuario',1)

INSERT INTO areaRecursos(nombre_area,id_area_permisos) VALUES 
('Lista de Empleados',2)
INSERT INTO areaRecursos(nombre_area,id_area_permisos) VALUES 
('Gestion empleado',2)
INSERT INTO areaRecursos(nombre_area,id_area_permisos) VALUES 
('Graficas empleado',2)


INSERT INTO usuario(username,password,email,activo) VALUES
('Jorge',12345,'pransful@gmail.com',1)

SELECT * FROM usuario

INSERT INTO areaPermisos(nombre_area,usuario_permisos_id) VALUES
('usuarios',1)

INSERT INTO areaPermisos(nombre_area,usuario_permisos_id) VALUES
('empleados',1)

SELECT * FROM areaPermisos

INSERT INTO permisosRecursos(PK_permisos_id,crear,modificar,leer,eliminar,area_permisos) VALUES
(1,1,1,1,1,1)

INSERT INTO permisosRecursos(PK_permisos_id,crear,modificar,leer,eliminar,area_permisos) VALUES
(2,1,1,1,1,1)

SELECT * FROM permisosRecursos

SELECT * FROM areaPermisos

INSERT INTO permisosRecursos(PK_permisos_id,crear,modificar,leer,eliminar,area_permisos) VALUES
(1,1,1,1,1,1)

INSERT INTO permisosRecursos(PK_permisos_id,crear,modificar,leer,eliminar,area_permisos) VALUES
(2,1,1,1,1,1)

SELECT * FROM permisosRecursos


CREATE TABLE cliente(
	id_cliente INT IDENTITY(1,1) NOT NULL,
	id_usuario BIGINT NOT NULL,
	nombre_cliente VARCHAR(100) NOT NULL,
	direccion VARCHAR(100) NOT NULL,
	CONSTRAINT PK_PRIMARY_KEY_CLIENTE PRIMARY KEY(id_cliente),
	CONSTRAINT FK_ID_USUARIO FOREIGN KEY(id_usuario) REFERENCES usuario(id_usuario)
)


CREATE TABLE notificacion(
	id_notificacion INT IDENTITY(1,1) NOT NULL,
	id_usuario_emisor BIGINT,
	id_usuario_receptor BIGINT NOT NULL,
	titulo VARCHAR(100) NOT NULL,
	mensaje VARCHAR(800) NOT NULL,
	tipo INT NOT NULL,
	fecha DATETIME NOT NULL,
	leida BIT NOT NULL,
	CONSTRAINT PK_ID_NOTIFICACION PRIMARY KEY(id_notificacion),
	CONSTRAINT FK_ID_USUARIO_EMISOR FOREIGN KEY(id_usuario_emisor) REFERENCES usuario(id_usuario),
	CONSTRAINT FK_ID_USUARIO_RECEPTOR FOREIGN KEY(id_usuario_receptor) REFERENCES usuario(id_usuario)
)



EXEC sp_rename 'dbo.empleado.id_usuario', 'usuario_creacion', 'COLUMN';
EXEC sp_rename 'dbo.empleado.usuarioCreacion', 'usuario_creacion', 'COLUMN';

ALTER TABLE empleado
ADD telefono VARCHAR(20),direccion VARCHAR(80)

ALTER TABLE empleado
ADD coordenadas VARCHAR(100)

ALTER TABLE empleado
ADD CONSTRAINT FK_USUARIO_CREACION FOREIGN KEY (usuario_creacion) REFERENCES usuario (id_usuario)

INSERT INTO empleado(nombre,apellido,cargo,fecha_ingreso,usuario_creacion,telefono,direccion) values
('Anacleto','Varcarcel','Mantenimiento','2026-09-28T14:30:00',1,'32569856','Calle 127 a 33')

ALTER TABLE empleado
ALTER COLUMN fecha_ingreso DATETIME