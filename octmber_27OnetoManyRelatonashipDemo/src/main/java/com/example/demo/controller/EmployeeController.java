package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.dto.EmployeeDto;
import com.example.demo.entity.Employee;
import com.example.demo.service.EmployeeService;

/**
 * EmployeeController
 *
 * This controller handles all requests related to Employees.
 * You can use it to add a new employee and get employee details by ID.
 *
 * Author: Ashok Pawar
 * Date: 2025-10-27
 */
@RestController
@RequestMapping("/employee")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    /**
     * Add a new employee with address details.
     *
     * @param dto Employee data with name, email, salary, and address list
     * @return A message saying the employee is created
     */
    @PostMapping
    public ResponseEntity<String> addEmployee(@RequestBody EmployeeDto dto) {
        employeeService.saveEmployee(dto);
        return new ResponseEntity<>("✅ Employee added successfully!", HttpStatus.CREATED);
    }

    /**
     * Get employee details by their ID.
     *
     * @param id The employee ID
     * @return Employee details if found, or "Not Found" message
     */
    @GetMapping("/{id}")
    public ResponseEntity<?> getEmployee(@PathVariable int id) {
        Employee employee = employeeService.getEmployee(id);
        if (employee != null) {
            return new ResponseEntity<>(employee, HttpStatus.OK);
        } else {
            return new ResponseEntity<>("❌ Employee not found", HttpStatus.NOT_FOUND);
        }
    }
}
