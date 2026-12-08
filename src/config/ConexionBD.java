package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {

    private static final String URL = "jdbc:mysql://localhost:3306/radioagenda"
            + "?serverTimezone=Europe/Madrid&allowPublicKeyRetrieval=true&useSSL=false";
    private static final String USER = "root";
    private static final String PASSWORD = ""; 

    public static Connection getConexion() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static void main(String[] args) {
        try (Connection con = getConexion()) {
            System.out.println("¡Conectado correctamente a RadioAgenda!");
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
    }
}