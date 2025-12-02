package com.example.reservation;

import java.sql.Connection;
import java.sql.Statement;
public class DatabaseSetup {
    public static void initialize() {
        String sql = """
            CREATE TABLE IF NOT EXISTS Persone (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                nom TEXT NOT NULL,
                prenom TEXT NOT NULL,
                  role TEXT NOT NULL,
                password TEXT NOT NULL,
                  gmail TEXT NOT NULL,
                    tel INTEGER NOT NULL,
                
            );
        """;

        try (Connection conn = DatabaseConnection.connect();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
            System.out.println("✅ Table 'Persone' ready.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

