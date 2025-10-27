package com.example.demo.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.entity.Address;

/**
 * AddressRepo
 *
 * This interface acts as the Data Access Layer (Repository) for the Address entity.
 * It provides built-in CRUD (Create, Read, Update, Delete) operations using Spring Data JPA.
 *
 * You don’t need to write SQL queries manually — Spring will automatically handle it.
 *
 * Example methods available:
 * - save(Address address)
 * - findById(Integer id)
 * - findAll()
 * - deleteById(Integer id)
 *
 * Author: Ashok Pawar
 * Date: 2025-10-27
 */
public interface AddressRepo extends JpaRepository<Address, Integer> {

    // You can also add custom queries here later if needed.
    // Example:
    // List<Address> findByCity(String city);
}
