package com.isa.employeeapp.dao;

import com.isa.employeeapp.config.DatabaseConnection;
import com.isa.employeeapp.model.Employee;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object (DAO) for the Employee entity.
 * This class handles all database operations (CRUD) for employees.
 */
public class EmployeeDAO {

    /**
     * Retrieves all employees from the database.
     *
     * @return A list of all employees.
     */
    public List<Employee> getAllEmployees() {
        List<Employee> employees = new ArrayList<>();
        String sql = "SELECT * FROM employees";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                employees.add(new Employee(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("position"),
                        rs.getDouble("salary")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Error fetching employees: " + e.getMessage());
        }
        return employees;
    }

    /**
     * Checks if an email address already exists in the database, excluding a specific employee ID.
     * This is used to prevent duplicate emails when adding or updating employees.
     *
     * @param email The email to check.
     * @param employeeIdToExclude The ID of the employee to exclude from the check (use 0 when adding a new employee).
     * @return true if the email exists for another employee, false otherwise.
     */
    public boolean isEmailExists(String email, int employeeIdToExclude) {
        String sql = "SELECT COUNT(*) FROM employees WHERE email = ? AND id != ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, email);
            pstmt.setInt(2, employeeIdToExclude);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        } catch (SQLException e) {
            System.err.println("Error checking email existence: " + e.getMessage());
        }
        return false;
    }


    /**
     * Adds a new employee to the database.
     *
     * @param employee The employee to add.
     * @return true if the operation was successful, false otherwise.
     */
    public boolean addEmployee(Employee employee) {
        String sql = "INSERT INTO employees(name, email, position, salary) VALUES(?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, employee.name());
            pstmt.setString(2, employee.email());
            pstmt.setString(3, employee.position());
            pstmt.setDouble(4, employee.salary());

            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
        } catch (SQLException e) {
            System.err.println("Error adding employee: " + e.getMessage());
            return false;
        }
    }

    /**
     * Updates an existing employee's information in the database.
     *
     * @param employee The employee with updated information.
     * @return true if the operation was successful, false otherwise.
     */
    public boolean updateEmployee(Employee employee) {
        String sql = "UPDATE employees SET name = ?, email = ?, position = ?, salary = ? WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, employee.name());
            pstmt.setString(2, employee.email());
            pstmt.setString(3, employee.position());
            pstmt.setDouble(4, employee.salary());
            pstmt.setInt(5, employee.id());

            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
        } catch (SQLException e) {
            System.err.println("Error updating employee: " + e.getMessage());
            return false;
        }
    }

    /**
     * Deletes an employee from the database by their ID.
     *
     * @param employeeId The ID of the employee to delete.
     * @return true if the operation was successful, false otherwise.
     */
    public boolean deleteEmployee(int employeeId) {
        String sql = "DELETE FROM employees WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, employeeId);

            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
        } catch (SQLException e) {
            System.err.println("Error deleting employee: " + e.getMessage());
            return false;
        }
    }
}
