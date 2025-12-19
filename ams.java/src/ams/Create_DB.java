// package ams;

// import java.sql.Connection; 
// import java.sql.DriverManager;
// import java.sql.SQLException;
// import java.sql.Statement;

// public class Create_DB{
//     Connection c;
//     Statement s;

//     public Create_DB () {
//         try {
//             Class.forName("com.mysql.cj.jdbc.Driver");
//             c = DriverManager.getConnection("jdbc:mysql://airplanemanagementsystem", "root", "Abhijeet@8989015618");
//             s = c.createStatement();
//         } catch (Exception e) {
//             System.out.println("FATAL ERROR: Failed to connect to the database.");
//             e.printStackTrace();
//         }
    
//     }

// }

// package ams;
// import java.sql.*;

// public class Create_DB {

//     Connection c;
//     Statement s;

//     static final String DB_URL = "jdbc:mysql://localhost:3306/";
//     static final String USER = "root";
//     static final String PASS = "Abhijeet@8989015618";

//     public static void main(String [] args){
//         try (Connection c = DriverManager.getConnection(DB_URL, USER, PASS);
//     Statement s = c.createStatement();) {
//             String sql = "CREATE DATABASE IF NOT EXIST airplanemanagementsystem";
//             s.executeUpdate(sql);
//             System.out.println("Database created successfully");
//         } catch (Exception e) {
//             // TODO: handle exception
//             e.printStackTrace();
//         }
//     }
// }

package ams;

import java.sql.Connection; 
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Create_DB {

    Connection c;
    Statement s;

    // Corrected URL: Added localhost:3306 and the correct driver loading
    public Create_DB () {
        try {
            // 1. Load the JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver"); 
            
            // 2. Establish Connection (Connecting to the specific database)
            // Use the full URL with host, port, and database name
            c = DriverManager.getConnection("jdbc:mysql://localhost:3306/airplanemanagementsystem", "root", "Abhijeet@8989015618");
            
            // 3. Create Statement
            s = c.createStatement();
            
            // Optional: Create the login table if it doesn't exist
            String createTable = "CREATE TABLE IF NOT EXISTS login (username VARCHAR(50), password VARCHAR(50))";
            s.executeUpdate(createTable);
            
            // Optional: Insert a test user if the table is empty (for first run)
            // String insertUser = "INSERT INTO login (username, password) VALUES ('test', '12345')";
            // s.executeUpdate(insertUser);

        } catch (Exception e) {
            System.out.println("FATAL ERROR: Failed to connect to the database. Check if MySQL is running, if the driver is in the classpath, and if the database 'airplanemanagementsystem' exists.");
            e.printStackTrace();
            // This is important: The connection failed, but the program continues running
        }
    }
    
    // Note: Removed the main method, as it's only needed for the one-time database creation.
    // If you need to create the database initially, run the previous version's main method once.
}