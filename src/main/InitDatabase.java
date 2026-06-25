package main;

import database.DBConnection;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class InitDatabase {

    public static void main(String[] args) {
        String sqlFilePath = "sql/create_tables.sql";
        try {
            String content = new String(Files.readAllBytes(Paths.get(sqlFilePath)));
            try (Connection conn = DBConnection.getConnection()) {
                if (conn == null) {
                    System.out.println("Failed to connect to database for initialization.");
                    return;
                }
                try {
                    conn.setAutoCommit(false);
                    try (Statement stmt = conn.createStatement()) {
                        System.out.println("Initializing SkillBridge database schema...");
                        stmt.execute(content);
                        conn.commit();
                        System.out.println("Database tables and seed data created successfully!");
                    } catch (SQLException e) {
                        conn.rollback();
                        System.out.println("SQL execution failed: " + e.getMessage());
                        e.printStackTrace();
                    }
                } catch (SQLException e) {
                    System.out.println("Database error during transaction: " + e.getMessage());
                }
            } catch (SQLException e) {
                System.out.println("Database connection close error: " + e.getMessage());
            }
        } catch (IOException e) {
            System.out.println("Failed to read SQL schema file: " + e.getMessage());
        }
    }
}
