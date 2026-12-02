package com.example.jdbc;

import java.sql.*;
/*
Connects to the vetclinic database and prints only the Pet ID and it's name. But gets every information from Pet.
With adding result.getInt(3/4); in the list IO.println would it be possible to print also the owner_id and the species_id.
 */
public class DelC_JDBC {

    static void main () {
        Connection conn = DbConnector.connect();
        if (conn == null) {
            return;
        }

        try (conn) {
            String sql = "select * from pet";
            try (PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet result = ps.executeQuery()){
                while (result.next()){
                 IO.println(result.getInt(1) + "  | " + result.getString(2));
                }
            }

            String name = IO.readln("Name the Pet you are looking for: ");
            findPetsByName(conn, name);

        } catch (SQLException e) {
            IO.println(e);
        }

    } 

    static void findPetsByName(Connection conn, String name) {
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
