package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL =
            "jdbc:postgresql://localhost:5432/skillbridge";

    private static final String USER = "postgres";

    private static final String PASSWORD = "admin";

    public static Connection getConnection() {

        try {

            Class.forName("org.postgresql.Driver");

            return DriverManager.getConnection(
                    URL,
                    USER,
                    PASSWORD);

        } catch (ClassNotFoundException e) {

            System.out.println("PostgreSQL Driver Not Found");

        } catch (SQLException e) {

            System.out.println("Database Connection Failed");
        }

        return null;
    }
}