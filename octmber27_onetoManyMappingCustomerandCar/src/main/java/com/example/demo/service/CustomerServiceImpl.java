package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.CustomerDto;
import com.example.demo.entity.Car;
import com.example.demo.entity.Customer;
import com.example.demo.repo.CarRepo;
import com.example.demo.repo.CustomerRepo;

@Service
public class CustomerServiceImpl implements CustomerService {

    @Autowired
    private CustomerRepo customerRepo;

    @Autowired
    private CarRepo carRepo;

    @Override
    public void saveCustomer(CustomerDto dto) {
        if (dto == null) return; // Safety check

        // Create Customer entity from DTO
        Customer customer = new Customer();
        customer.setFullname(dto.getFullname());
        customer.setEmail(dto.getEmail());
        customer.setDesignation(dto.getDesignation());

        // Save customer first to generate ID
        Customer savedCustomer = customerRepo.save(customer);

        // Save each car linked to the customer
        List<Car> carList = dto.getCars();
        if (carList != null && !carList.isEmpty()) 
        {
            for (Car car : carList) {
                car.setCustomer(savedCustomer);
                carRepo.save(car);
            }
        }
    }

    @Override
    public Customer getCustomerById(int id) {
        return customerRepo.findById((long) id).get();
    }
}
