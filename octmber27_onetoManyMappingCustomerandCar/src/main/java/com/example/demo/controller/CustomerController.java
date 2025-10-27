package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.CustomerDto;
import com.example.demo.entity.Customer;
import com.example.demo.service.CustomerService;



@RestController
public class CustomerController {
	
	@Autowired
	CustomerService customerService;
	
	@PostMapping("/save")
	public ResponseEntity<String> addCustomer(@RequestBody CustomerDto dto) {
        customerService.saveCustomer(dto);
        return new ResponseEntity<>("✅ Customer  added successfully!", HttpStatus.CREATED);
    }
	@GetMapping("/{id}")
	public ResponseEntity<String>getCustomer(@PathVariable int id)
	{
		Customer customer =  customerService.getCustomerById(id);
		  return new ResponseEntity(customer, HttpStatus.OK);
		
	}
	
	
	
	

}
