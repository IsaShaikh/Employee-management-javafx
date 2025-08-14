package com.isa.employeeapp.model;

/**
 * Represents an employee record.
 * Using a Java Record for an immutable data-centric object.
 *
 * @param id        The unique ID of the employee.
 * @param name      The full name of the employee.
 * @param email     The email address of the employee.
 * @param position  The job position of the employee.
 * @param salary    The salary of the employee.
 */
public record Employee(int id, String name, String email, String position, double salary) {
}
