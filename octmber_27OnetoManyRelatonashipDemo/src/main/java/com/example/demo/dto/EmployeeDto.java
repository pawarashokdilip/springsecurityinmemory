package com.example.demo.dto;

import java.util.List;
import com.example.demo.entity.Address;

/**
 * EmployeeDto
 *
 * This class is a Data Transfer Object (DTO) used to receive and send
 * employee data between the frontend (API request) and backend (service layer).
 *
 * It carries employee information like name, email, salary, and a list of addresses.
 *
 * Author: Ashok Pawar
 * Date: 2025-10-27
 */
public class EmployeeDto {

    // Employee's full name
    private String name;

    // Employee's email address
    private String email;

    // Employee's salary
    private Integer sal;

    // List of addresses related to this employee
    private List<Address> addresses;

    // Getter and Setter for salary
    public Integer getSal() {
        return sal;
    }

    public void setSal(Integer sal) {
        this.sal = sal;
    }

    // Getter and Setter for name
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Getter and Setter for email
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    // Getter and Setter for addresses
    public List<Address> getAddresses() {
        return addresses;
    }

    public void setAddresses(List<Address> addresses) {
        this.addresses = addresses;
    }
}




/*🧠 Simple Explanation:

DTO (Data Transfer Object) → It helps to send or receive data in a clean format, usually between your frontend (like Postman, Angular, React) and backend (Spring Boot).

Why use it?

Keeps your entity class (database model) safe.

Helps control what data is exposed or accepted.

Fields Explained:

name → Employee’s name

email → Employee’s email

sal → Employee’s salary

addresses → A list that stores all addresses of the employee*/



