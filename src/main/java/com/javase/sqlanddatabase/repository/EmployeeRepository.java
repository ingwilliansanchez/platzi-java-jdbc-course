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
        Connection connection = DatabaseConnection.getConnection();
        if (connection == null) {
            throw new SQLException("No se pudo establecer la conexión con la base de datos.");
        }
        if (connection.getAutoCommit()){
            connection.setAutoCommit(false);
        }
        return connection;
    }

    @Override
    public List<Employee> findAll() throws SQLException {
        List<Employee> employeeList = new ArrayList<>();

        try ( Connection connection = getConnection();
            Statement stmt = getConnection().createStatement();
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
        try (
            Connection connection = getConnection();
            PreparedStatement stmt = connection.prepareStatement("SELECT * FROM employees WHERE id = ?")) {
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
        String sql; //= "INSERT INTO employees (first_name, last_name, email, phone_number, salary) VALUES (?, ?, ?, ?, ?)";

        if (t.getId() > 0) {
            // Update existing employee
            sql = "UPDATE employees SET first_name = ?, last_name = ?, email = ?, phone_number = ?, salary = ? WHERE id = ?";
        } else {
            // Insert new employee
            sql = "INSERT INTO employees (first_name, last_name, email, phone_number, salary) VALUES (?, ?, ?, ?, ?)";
        }
        //Try with resources to automatically close the PreparedStatement
        try (
            Connection connection = getConnection();
            PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, t.getFirstName());
            stmt.setString(2, t.getLastName());
            stmt.setString(3, t.getEmail());
            stmt.setString(4, t.getPhoneNumber());
            stmt.setFloat(5, t.getSalary());
            if (t.getId() > 0) {
                stmt.setInt(6, t.getId());
            }
            //Execute the update to insert or update the employee in the database
            stmt.executeUpdate();
            getConnection().commit();
        } catch (SQLException e) {
            e.printStackTrace();
            getConnection().rollback();
            throw e; // Rethrow the exception to be handled by the caller
        }
    }

    @Override
    public void delete(int id) throws SQLException {
        try (
            Connection connection = getConnection();
            PreparedStatement stmt = connection.prepareStatement("DELETE FROM employees WHERE id = ?")) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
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
