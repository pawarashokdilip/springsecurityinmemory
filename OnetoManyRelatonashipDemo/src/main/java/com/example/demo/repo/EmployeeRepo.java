package com.example.demo.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.entity.Employee;

/**
 * EmployeeRepo
 *
 * This interface is the Data Access Layer (Repository) for the Employee entity.
 * It allows you to perform database operations like:
 *  ➤ Save a new employee
 *  ➤ Get all employees
 *  ➤ Find employee by ID
 *  ➤ Delete employee by ID
 *
 * Spring Data JPA automatically provides all these methods — 
 * so you don’t have to write any SQL queries yourself.
 *
 * Example built-in methods:
 * - save(Employee employee)
 * - findById(Integer id)
 * - findAll()
 * - deleteById(Integer id)
 *
 * Author: Ashok Pawar  
 * Date: 2025-10-27
 */
public interface EmployeeRepo extends JpaRepository<Employee, Integer> {

    // You can also create custom finder methods here if needed.
    // Example:
    // List<Employee> findByEmail(String email);
}
