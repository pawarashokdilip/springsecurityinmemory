package com.example.demo.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.Customer;

public interface CustomerRepo extends JpaRepository<Customer, Long> {
    // No additional methods needed for basic CRUD
}
