package com.javase.sqlanddatabase;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class Main {
    public static void main(String[] args) {
        String url = "jdbc:mysql://mysql:3306/java_course";
        String username = "java_user";
        String password = "java_dev_password";

        try (
            Connection conn = DriverManager.getConnection(url, username, password);
            PreparedStatement pstmt = conn.prepareStatement("INSERT INTO users(name, email, password, create_time) VALUES(?, ?, ?, NOW())");
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM users")
        ) {
            //To the Database connection need to add the MYSQL JDBC driver dependency in the pom.xml file.
            //For intance the connection athrough to DriverManager class, you have to use the getConnection() method and parsing the parameters such as URL, username and password.

            // 1. INSERT register user
            // For inserting a new user into the database, you have to use the INSERT SQL stament and the PreparedStament class.
            String insertSql = "INSERT INTO users(name, email, password, create_time) VALUES(?, ?, ?, NOW())";
            pstmt.setString(1, "John Doe");
            pstmt.setString(2, "john.doe1@example.com");
            pstmt.setString(3, "password123");

            pstmt.executeUpdate();
            System.out.println("User registered successfully!");

            //2. UPDATE register user
            String updateSql = "UPDATE users SET name = ? WHERE email = ?";
            pstmt.setString(1, "Jane Doe");
            pstmt.setString(2, "john.doe1@example.com");

            pstmt.executeUpdate();
            System.out.println("User updated successfully!");

            //3.DELETE register user
            String deleteSql = "DELETE FROM users WHERE email = ?";
            pstmt.setString(1, "john.doe1@example.com");

            pstmt.executeUpdate();
            System.out.println("User deleted successfully!");

            //3. SELECT users
            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String email = rs.getString("email");
                System.out.println("User ID: " + id + ", Name: " + name + ", Email: " + email);
            }
            
        }catch (Exception e){
            e.printStackTrace();
            System.out.println("Connection failed!");
        }
        
        System.out.println("Hello world!");
    }
}