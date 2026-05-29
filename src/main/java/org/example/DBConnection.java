package org.example;


import java.sql.*;

public class DBConnection {
    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/company",
                    "root",
                    "xxyyzz"
            );
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}