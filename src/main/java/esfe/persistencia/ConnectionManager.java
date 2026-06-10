package esfe.persistencia; // Indica que esta clase pertenece al paquete "persistencia"

import java.sql.Connection; // Importa la clase Connection para manejar la conexión con la base de datos
import java.sql.DriverManager; // Importa DriverManager para crear la conexión con SQL Server
import java.sql.SQLException; // Importa SQLException para manejar errores relacionados con SQL

public class ConnectionManager { // Clase encargada de administrar la conexión con la base de datos

    private static final String URL =
            "jdbc:sqlserver://ASUSCARLOSZ\\MSSQLSERVER01;" + // Dirección del servidor SQL Server y nombre de la instancia
                    "databaseName=SecurityDB2025;" + // Nombre de la base de datos a la que se conectará el sistema
                    "encrypt=true;" + // Activa el cifrado en la conexión
                    "trustServerCertificate=true;"; // Permite confiar en el certificado del servidor

    private static final String USER = "securityapp_user"; // Usuario de SQL Server que se usará para iniciar la conexión
    private static final String PASSWORD = "SecurityApp123!"; // Contraseña del usuario de SQL Server

    public static Connection getConnection() throws SQLException {
        // Método que devuelve una conexión activa con la base de datos.
        // Se usa desde otras clases, como UserDAO, para poder ejecutar consultas SQL.

        return DriverManager.getConnection(URL, USER, PASSWORD);
        // Crea y retorna la conexión usando la URL, el usuario y la contraseña definidos arriba.
    }
}