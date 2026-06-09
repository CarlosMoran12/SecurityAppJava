package esfe.persistencia;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionManager {

    private static final String URL =
            "jdbc:sqlserver://ASUSCARLOSZ\\MSSQLSERVER01;" +
                    "databaseName=SecurityDB2025;" +
                    "encrypt=true;" +
                    "trustServerCertificate=true;";

    private static final String USER = "securityapp_user";
    private static final String PASSWORD = "SecurityApp123!";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}