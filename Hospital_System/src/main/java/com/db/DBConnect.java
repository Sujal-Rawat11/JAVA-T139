package com.db;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnect {
    
    private static Connection conn;
    
    public static Connection getConn() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Updated URL for MySQL 8+
            String url = "jdbc:mysql://localhost:3306/hospital_2"
                       + "?useSSL=false"
                       + "&allowPublicKeyRetrieval=true"
                       + "&serverTimezone=UTC";

            conn = DriverManager.getConnection(url, "root", "sujal8057");
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return conn;
    }
}