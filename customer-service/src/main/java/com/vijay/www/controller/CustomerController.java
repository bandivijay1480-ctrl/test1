package com.vijay.www.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vijay.www.entity.Customer;
import com.vijay.www.service.CustomerService;

@RestController
@RequestMapping("/customer")
public class CustomerController {
	
	@Autowired
	CustomerService customerService;
	
	@PostMapping("/add")
	public Customer addCustomer(@RequestBody Customer customer) {
		return customerService.addCustomer(customer);
	}
  @GetMapping("/fetch")
  public List<Customer> findAllCustomers() {
	  return customerService.findAllCustomers();
  }
  @GetMapping("/fetch/{custId}")
  public Customer findCustomer(@PathVariable Long custId){
	  return customerService.findCustomer(custId);
  }
  @PutMapping("/update")
  public Customer updateCustomer(@RequestBody Customer customer) {
	  return customerService.updateCustomer(customer);
  }
    @DeleteMapping("/delete/{custId}")
    public String deleteCustomer(@PathVariable Long custId) {
    	return customerService.deleteCustomer(custId);
  }
}











