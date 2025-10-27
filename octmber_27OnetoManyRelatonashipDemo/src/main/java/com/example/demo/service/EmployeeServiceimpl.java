package com.example.demo.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demo.dto.EmployeeDto;
import com.example.demo.entity.Address;
import com.example.demo.entity.Employee;
import com.example.demo.repo.AddressRepo;
import com.example.demo.repo.EmployeeRepo;

/**
 * EmployeeServiceImpl
 *
 * This class implements the EmployeeService interface and contains the business logic 
 * for saving and retrieving Employee data.
 *
 * Responsibilities:
 *  ➤ Save employee details (name, email, salary, and addresses)
 *  ➤ Retrieve employee details by ID
 *
 * Flow:
 *  1️⃣ Data comes from controller as EmployeeDto
 *  2️⃣ Convert DTO → Entity (Employee)
 *  3️⃣ Save employee in the database
 *  4️⃣ Save all addresses linked to that employee
 *
 * Author: Ashok Pawar  
 * Date: 2025-10-27
 */
@Service
public class EmployeeServiceimpl implements EmployeeService {

    // Injecting repository dependencies for database operations
    @Autowired
    private EmployeeRepo employeeRepo;

    @Autowired
    private AddressRepo addressRepo;

    /**
     * Saves a new Employee along with their list of addresses.
     *
     * @param dto The EmployeeDto object containing employee and address data.
     */
    @Override
    public void saveEmployee(EmployeeDto dto) {
        // Create a new Employee entity and copy data from DTO
        Employee e = new Employee();
        e.setName(dto.getName());
        e.setEmail(dto.getEmail());
        e.setSal(dto.getSal());

        // Save employee first to generate employee ID
        Employee savedEmployee = employeeRepo.save(e);

        // Get address list from DTO and assign the saved employee to each address
        List<Address> addressList = dto.getAddresses();
        for (Address a : addressList) {
            a.setEmployee(savedEmployee);
            addressRepo.save(a);
        }
    }

    /**
     * Retrieves an employee by their unique ID.
     *
     * @param id The unique identifier of the employee.
     * @return The Employee object found in the database.
     */
    @Override
    public Employee getEmployee(int id) {
        return employeeRepo.findById(id).get();
    }
}
