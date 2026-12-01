package com.example;

import java.sql.*;
/*
Connects to the vetclinic database and prints only the pet ID and it's name. But gets every information from pet.
With adding result.getInt(3/4); in the list IO.println would it be possible to print also the owner_id and the species_id.
 */
public class DelC_JDBC {

    static final String url = "jdbc:mysql://localhost:3306/vetclinic";

    static void main () {
        String username = System.getenv("MYSQL_USER"); // Benutzername aus Umgebungsvariable
        String password = System.getenv("MYSQL_PASS"); // Passwort aus Umgebungsvariable

        try (Connection conn = DriverManager.getConnection(url, username, password)) {
            String sql = "select * from pet";
            try (Statement statement = conn.createStatement();
            ResultSet result = statement.executeQuery(sql)){
                while (result.next()){
                 IO.println(result.getInt(1) + "  | " + result.getString(2));
                }
            }

            String name = IO.readln("Name the pet you are looking for: ");
            findPets(conn, name);

        } catch (SQLException e) {
            IO.println(e);
        }

    }

    static void findPets(Connection conn, String name) {
        String sql = "select pet_id, pet_name from pet where pet_name = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1, name);

            try (ResultSet result = ps.executeQuery()){
                while (result.next()) {
                    IO.println(result.getInt(1) + " |  " + result.getString(2));
                }
            }
        } catch (SQLException e) {
            IO.println(e);
        }
    }
}
