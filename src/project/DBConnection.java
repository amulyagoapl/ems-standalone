package project;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL = "jdbc:mysql://localhost:3306/employeedb"; // Change db name if needed
    private static final String USER = "root"; // Your DB username
    private static final String PASSWORD = "Amulya@123"; // Your DB password

    public static Connection getConnection() {
        Connection con = null;
        try {
            // Optional for newer JDBC versions (8+), but safe to include:
            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException e) {
            System.out.println("JDBC Driver not found.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Database connection failed.");
            e.printStackTrace();
        }

        return con;
    }
}
