package com.example.reservation;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class ClientDAO {

    public Client findByName(String name) {
        return DataStore.clients
                .stream()
                .filter(c -> c.nom.equals(name))
                .findFirst()
                .orElse(null);
    }
}


//
//public class ClientDAO {
//    public static void addClient(String name, String email) {
//        String sql = "INSERT INTO clients(name, email) VALUES(?, ?)";
//
//        try (Connection conn = DatabaseConnection.connect();
//             PreparedStatement pstmt = conn.prepareStatement(sql)) {
//            pstmt.setString(1, name);
//            pstmt.setString(2, email);
//            pstmt.executeUpdate();
//            System.out.println("✅ Client added successfully.");
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
//}