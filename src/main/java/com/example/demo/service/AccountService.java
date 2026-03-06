package com.example.demo.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Repository.AccountRepository;
import com.example.demo.Repository.CustomerRepository;
import com.example.demo.model.Account;
import com.example.demo.model.Customer;

@Service
public class AccountService {
	
	
	
	@Autowired
	private CustomerRepository crepo;
	
	private AccountRepository repo;
	
	
	public AccountService(AccountRepository repo)
	{
		this.repo=repo;
	}
	
	public String add(Account acc)
	{
	    Optional<Customer> op = crepo.findByUserId(acc.getUserId());

	    if (op.isEmpty()) {
	        return "Customer not found";
	    }

	    Customer cus = op.get();

	    // Activate KYC
	    cus.setKyc("active");
	    crepo.save(cus);

	    // Save account
	    repo.save(acc);

	    return "Details added successfully";
	}
	
	
	public double getBalance(Long userId) {
	    Account account = repo.findByUserId(userId)
	            .orElseThrow(() -> new RuntimeException("User not found"));
	    
	    return account.getBalance();
	}
}
