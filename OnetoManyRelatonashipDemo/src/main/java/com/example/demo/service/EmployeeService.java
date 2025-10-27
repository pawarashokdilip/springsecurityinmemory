package com.example.demo.service;

import com.example.demo.dto.EmployeeDto;
import com.example.demo.entity.Employee;

/**
 * EmployeeService
 *
 * This interface defines the main business operations for Employee management.
 * It acts as a middle layer between the Controller and Repository.
 *
 * Responsibilities:
 *  ➤ Handle employee-related business logic
 *  ➤ Communicate between Controller and Repository layers
 *  ➤ Process Employee data using DTOs before saving to the database
 *
 * Methods:
 *  - saveEmployee(EmployeeDto dto): Saves an employee along with their addresses.
 *  - getEmployee(int id): Fetches employee details by their unique ID.
 *
 * Author: Ashok Pawar  
 * Date: 2025-10-27
 */
public interface EmployeeService {

    /**
     * Save a new employee with their addresses.
     *
     * @param dto The Employee data transfer object containing employee details.
     */
    void saveEmployee(EmployeeDto dto);

    /**
     * Fetch an employee by their ID.
     *
     * @param id The unique identifier of the employee.
     * @return The Employee object if found, otherwise null.
     */
    Employee getEmployee(int id);
}
