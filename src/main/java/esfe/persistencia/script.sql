CREATE DATABASE SecurityDB2025;
-- Crea una nueva base de datos llamada SecurityDB2025.
GO
-- GO separa los bloques de instrucciones en SQL Server.

USE SecurityDB2025;
-- Indica que a partir de este punto se trabajará dentro de la base de datos SecurityDB2025.
GO

CREATE TABLE Users (
                       id INT PRIMARY KEY IDENTITY(1,1),
    -- Campo identificador único del usuario.
    -- INT significa número entero.
    -- PRIMARY KEY indica que este campo será la llave principal de la tabla.
    -- IDENTITY(1,1) hace que el id se genere automáticamente empezando en 1 y aumentando de 1 en 1.

                       name VARCHAR(100) NOT NULL,
    -- Campo para guardar el nombre del usuario.
    -- VARCHAR(100) permite texto de hasta 100 caracteres.
    -- NOT NULL indica que este campo es obligatorio.

                       passwordHash VARCHAR(64) NOT NULL,
    -- Campo para guardar la contraseña en formato hash.
    -- VARCHAR(64) se usa porque el hash SHA-256 genera 64 caracteres en hexadecimal.
    -- NOT NULL indica que la contraseña es obligatoria.

                       email VARCHAR(200) NOT NULL UNIQUE,
    -- Campo para guardar el correo electrónico del usuario.
    -- VARCHAR(200) permite texto de hasta 200 caracteres.
    -- NOT NULL indica que el email es obligatorio.
    -- UNIQUE evita que existan dos usuarios con el mismo correo.

                       status TINYINT NOT NULL
    -- Campo para guardar el estado del usuario.
    -- TINYINT guarda números pequeños.
    -- En este proyecto usamos:
    -- 1 = usuario activo
    -- 0 = usuario inactivo
);
-- Crea la tabla Users con los campos necesarios para manejar usuarios del sistema.
GO