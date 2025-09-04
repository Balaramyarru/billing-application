package com.fireworks.billing.ServiceImpl;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fireworks.billing.DTO.CustomerDTO;
import com.fireworks.billing.Repo.CustomerRepos;
import com.fireworks.billing.Service.CustomerService;

import java.util.List;
import java.util.Optional;

@Service
public class CustomerServiceImpl implements CustomerService{

    @Autowired
    private CustomerRepos repository;

    // Save a single customer
    public CustomerDTO saveCustomer(CustomerDTO customer) {
        // Optional: Check for duplicate email
        if (repository.existsByEmail(customer.getEmail())) {
        	
       	
            throw new RuntimeException("Customer with email already exists: " + customer.getEmail());
        }
        return repository.save(customer);
    }

    // Get all customers
    public List<CustomerDTO> getAllCustomers() {
        return repository.findAll();
    }

    // Get customer by ID
    public Optional<CustomerDTO> getCustomerById(Long id) {
        return repository.findById(id);
    }
}

