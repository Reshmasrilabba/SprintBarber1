package com.cappack8.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cappack8.model.Barber;
import com.cappack8.model.Customer;
import com.cappack8.repository.CustomerRepository;

@Service
public class CustomerDao {
	
	@Autowired
	CustomerRepository cRepo;
	
	public Customer addCustomer(Customer customer) {
		return cRepo.save(customer);
	}

	public List<Customer> viewAllCustomers() {
		// TODO Auto-generated method stub
		return cRepo.findAll();
	}
	
	

}
