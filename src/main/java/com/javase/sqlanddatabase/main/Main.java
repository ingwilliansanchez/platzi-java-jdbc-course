package com.javase.sqlanddatabase.main;

import java.sql.Connection;
import java.sql.SQLException;


import com.javase.sqlanddatabase.model.Employee;
import com.javase.sqlanddatabase.repository.EmployeeRepository;
import com.javase.sqlanddatabase.repository.Repository;
import com.javase.sqlanddatabase.util.DatabaseConnection;

public class Main {
    public static void main(String[] args)  throws SQLException{
         try (Connection connection = DatabaseConnection.getInstance()){
            Repository<Employee> employeeRepository = new EmployeeRepository();

            employeeRepository.findAll().forEach(System.out::println);
         }
    }
}