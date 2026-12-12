package com.javase.sqlanddatabase.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    //Declare the database connection parameters as static variables
    public static String url = "jdbc:mysql://mysql:3306/java_course";
    public static String username = "java_user";
    public static String password = "java_dev_password";

    private static Connection connection;

    public static Connection getInstance() throws SQLException {
        //The main method is empty, as this class is intended to be used for establishing a database connection.
        try{
            if (connection == null) connection = DriverManager.getConnection(url,username,password);
            System.out.println("Connection is already established.");
        }catch (SQLException e){
            System.out.println("Connection is not established yet.");
            e.printStackTrace();
        }
        return connection;
    }
}
