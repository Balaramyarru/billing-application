package com.fireworks.billing.Service;

import java.util.List;
import java.util.Optional;

import com.fireworks.billing.DTO.CustomerDTO;

public interface CustomerService {
	
	public CustomerDTO saveCustomer(CustomerDTO customer);
	
	public List<CustomerDTO> getAllCustomers();
	
	public Optional<CustomerDTO> getCustomerById(Long id);

}
