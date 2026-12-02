package cl.duocuc.registrokanto.service;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbConexion {
    private static final String URL = "jdbc:mysql://localhost:3306/registrokanto";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    public static Connection getConexion() throws SQLException {
        return DriverManager.getConnection(URL,USER,PASSWORD);
    }
}
