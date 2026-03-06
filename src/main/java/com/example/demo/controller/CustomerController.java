package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Repository.CustomerRepository;
import com.example.demo.model.Customer;
import com.example.demo.service.CustomerService;


@RestController
public class CustomerController {
	
	@Autowired
	private CustomerService ser;
	
	@PostMapping("/addcustomer")
	public String addCustomer(@RequestBody Customer customer)
	{
		String res=ser.add(customer);
		return res;
	}

}
