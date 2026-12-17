package com.vijay.www.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vijay.www.entity.Customer;
import com.vijay.www.exception.ResourceNotFoundException;
import com.vijay.www.repository.CustomerRepository;

@Service
public class CustomerService {
	
	@Autowired
	CustomerRepository customerRepository;
	
	public Customer addCustomer(Customer customer) {
		return customerRepository.save(customer);
	}
    
	public List<Customer> findAllCustomers(){
		return customerRepository.findAll();
	}
	public Customer findCustomer(Long custId){
		
		return customerRepository.findById(custId).orElseThrow(()-> new ResourceNotFoundException("Id Not Found"));
	}
	public Customer updateCustomer(Customer customer) {
		Customer cust = customerRepository.findById(customer.getCustId()).orElseThrow(()-> new ResourceNotFoundException("Id Not Found"));
		cust.setCustName(customer.getCustName());
		cust.setCustAdd(customer.getCustAdd());
		return customerRepository.save(cust);
	}
	public String deleteCustomer(Long custId) {
		Customer del = customerRepository.findById(custId).orElseThrow(()-> new ResourceNotFoundException("Id Not Found"));
		customerRepository.delete(del);
		return "Record Deleted";
	}
}
