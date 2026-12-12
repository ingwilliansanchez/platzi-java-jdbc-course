package com.javase.sqlanddatabase.util;

import java.sql.Connection;
import java.sql.SQLException;

import org.apache.commons.dbcp2.BasicDataSource;

public class DatabaseConnection {
    //Declare the database connection parameters as static variables
    public static String url = "jdbc:mysql://mysql:3306/java_course";
    public static String username = "java_user";
    public static String password = "java_dev_password";

    private static BasicDataSource pool;

    public static BasicDataSource getInstance() throws SQLException {
        //The main method is empty, as this class is intended to be used for establishing a database connection.
        
        if (pool == null) {
            pool = new BasicDataSource();
            pool.setUrl(url);
            pool.setUsername(username);
            pool.setPassword(password);
            pool.setDefaultAutoCommit(true);

            pool.setInitialSize(3);
            pool.setMinIdle(3);
            pool.setMaxIdle(10);
            pool.setMaxTotal(10);
            
        }
        System.out.println("Connection is already established.");
        return pool;
    }

    public static Connection getConnection() throws SQLException {
        return getInstance().getConnection();
    }
}
