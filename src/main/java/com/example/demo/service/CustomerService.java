package com.example.demo.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Repository.CustomerRepository;
import com.example.demo.model.Customer;
import com.example.demo.security.CustomUserDetails;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.Authentication;


@Service
public class CustomerService {
	
	
	@Autowired
	private CustomerRepository repo;
	
	
	public String add(Customer cus)
	{
		Authentication authentication =
		        SecurityContextHolder.getContext().getAuthentication();

		CustomUserDetails userDetails =
		        (CustomUserDetails) authentication.getPrincipal();

		Long userId = userDetails.getId();
		cus.setUserId(userId);
		repo.save(cus);
		return "Details added succesfully";
	}

}
