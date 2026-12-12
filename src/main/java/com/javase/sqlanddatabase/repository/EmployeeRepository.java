package com.javase.sqlanddatabase.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import com.javase.sqlanddatabase.model.Employee;
import com.javase.sqlanddatabase.util.DatabaseConnection;

public class EmployeeRepository implements Repository<Employee> {

    private Connection getConnection() throws SQLException {
        // Implement your logic to obtain a database connection here
        return DatabaseConnection.getInstance();
    }

    @Override
    public List<Employee> findAll() throws SQLException {
        List<Employee> employeeList = new ArrayList<>();

        try (Statement stmt = getConnection().createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM employees")) {
            while (rs.next()) {
                employeeList.add(mapRowToEmployee(rs));
            }
        }catch (SQLException e) {
            e.printStackTrace();
            throw e; // Rethrow the exception to be handled by the caller
        }

        return employeeList;
    }

    @Override
    public Employee findById(int id) throws SQLException {
        // TODO Auto-generated method stub
        Employee employee = null;
        try (PreparedStatement stmt = getConnection().prepareStatement("SELECT * FROM employees WHERE id = ?")) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    employee = mapRowToEmployee(rs);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            throw e; // Rethrow the exception to be handled by the caller
        }
        return employee;
    }

    @Override
    public void save(Employee t) throws SQLException {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'save'");
    }

    @Override
    public void delete(int id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'delete'");
    }

    private Employee mapRowToEmployee(ResultSet rs) throws SQLException {
        Employee employee = new Employee();
        employee.setId(rs.getInt("id"));
        employee.setFirstName(rs.getString("first_name"));
        employee.setLastName(rs.getString("last_name"));
        employee.setEmail(rs.getString("email"));
        employee.setPhoneNumber(rs.getString("phone_number"));
        employee.setSalary(rs.getFloat("salary"));
        return employee;
    }

}
