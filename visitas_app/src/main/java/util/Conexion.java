package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
    private final static String URL = "jdbc:postgresql://localhost:5432/registrosdb";
    private final static String USER = "postgres";
    private final static String PW = "Montalvan07.";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PW);
    }
}
