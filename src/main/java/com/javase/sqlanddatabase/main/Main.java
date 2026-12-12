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

            System.out.println("All employees in the database");

            employeeRepository.findAll().forEach(System.out::println);

            //Insert a new employee
            System.out.println("Insert a new employee");
            Employee employee = new Employee();
            employee.setFirstName("Consuelo");
            employee.setLastName("Moreno Gamez");
            employee.setEmail("consuelo.moreno@wayneindustry.com");
            employee.setPhoneNumber("+1 25102012100");
            employee.setSalary(15000.0f); //The "f" suffix indicated that the number is a float literal
            employeeRepository.save(employee);

            employeeRepository.findAll().forEach(System.out::println);

            //Update an existing employee
            System.out.println("Update an existing employee");
            Employee existingEmployee = employeeRepository.findById(1);
            if (existingEmployee != null) {
                existingEmployee.setFirstName("Maria");
                existingEmployee.setLastName("Lafoe");
                employeeRepository.save(existingEmployee);
            }

            System.out.println("All employees after update");
            employeeRepository.findAll().forEach(System.out::println);

            //Delete an employee
            System.out.println("Delete an employee");
            employeeRepository.delete(1);
        

            employeeRepository.findAll().forEach(System.out::println);

         }
    }
}