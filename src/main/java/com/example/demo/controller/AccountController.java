package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Account;
import com.example.demo.security.CustomUserDetails;
import com.example.demo.service.AccountService;

@RestController
public class AccountController {
	
	@Autowired
	private AccountService ser;
	
	@PreAuthorize("hasRole('ADMIN')")
	@PostMapping("/addaccount")
	public String addAccount(@RequestBody Account acc)
	{
		String res=ser.add(acc);
		return res;
	}
	
	@GetMapping("/getbalance")
	public double getBalance()
	{
		Authentication authentication=SecurityContextHolder.getContext().getAuthentication();
		
		CustomUserDetails userDetails=(CustomUserDetails)authentication.getPrincipal();
		Long userId = userDetails.getId();
		return ser.getBalance(userId);
	}

}
