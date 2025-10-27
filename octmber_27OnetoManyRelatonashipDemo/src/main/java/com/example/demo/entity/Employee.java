package com.example.demo.entity;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

/**
 * Employee Entity
 *
 * This class represents the Employee table in the database.
 * One employee can have multiple addresses (One-to-Many relationship).
 *
 * Author: Ashok Pawar
 * Date: 2025-10-27
 */
@Entity
public class Employee {

    // Primary key (Auto-generated ID for each employee)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    // Basic employee details
    private String name;    // Employee name
    private String email;   // Employee email
    private Integer sal;    // Employee salary

    /**
     * Relationship mapping:
     * One employee → Many addresses
     * This means one employee can have multiple address entries.
     */
    @OneToMany(mappedBy = "employee", fetch = FetchType.EAGER)
    private List<Address> addresses;

    
    
    // ---------------- Getters and Setters ----------------

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }

    public Integer getSal() {
        return sal;
    }
    public void setSal(Integer sal) {
        this.sal = sal;
    }

    public List<Address> getAddresses() {
        return addresses;
    }
    public void setAddresses(List<Address> addresses) {
        this.addresses = addresses;
    }
}
