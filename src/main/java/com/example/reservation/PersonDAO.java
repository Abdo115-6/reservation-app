package com.example.reservation;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
public class PersonDAO {
    public static List<Persone> getAllUsers() {
        List<Persone> users = new ArrayList<>();
        String sql = "SELECT * FROM users";

        try (Connection conn = DatabaseConnection.connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                users.add(new Persone(
                        rs.getInt("id"),
                        rs.getInt("tel"),
                        rs.getString("nom"),
                        rs.getString("prenom"),
                        rs.getString("gmail"),
                        rs.getString("password"),

                        rs.getString("password")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return users;
    }
}

