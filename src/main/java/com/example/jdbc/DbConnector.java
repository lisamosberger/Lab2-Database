package com.example.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbConnector {

    static final String url = "jdbc:mysql://localhost:3306/vetclinic";

    static Connection connect () {
        String username = System.getenv("MYSQL_USER"); // Benutzername aus Umgebungsvariable
        String password = System.getenv("MYSQL_PASS"); // Passwort aus Umgebungsvariable

        try {
            return DriverManager.getConnection(url, username, password);
        } catch (SQLException e) {
            IO.println(e);
            return null;
        }
    }

}
