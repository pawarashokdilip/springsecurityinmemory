package com.example.demo.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.Car;

public interface CarRepo extends JpaRepository<Car, Long> {
    // No additional methods needed for basic CRUD
}
