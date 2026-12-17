package com.example.muebleria.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionMuebleria {
    private static final String URL = "jdbc:mysql://localhost:3306/Muebleria";
    private static final String USER = "root";

    private static final String PASSWORD = "";

    private ConexionMuebleria() {
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
