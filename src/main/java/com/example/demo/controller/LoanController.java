package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.example.demo.model.Loan;
import com.example.demo.service.LoanService;

@RestController
public class LoanController {

    @Autowired
    private LoanService lser;

    // User applies loan
    @PostMapping("/loan/apply")
    public String apply(@RequestBody Loan loan) {
        return lser.applyLoan(loan);
    }

    // Admin approves loan
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/loan/approve/{id}")
    public String approve(@PathVariable Long id) {
        return lser.approveLoan(id);
    }

    private String hasRole(String string) {
		// TODO Auto-generated method stub
		return null;
	}

	// Admin rejects loan
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/loan/reject/{id}")
    public String reject(@PathVariable Long id) {
        return lser.rejectLoan(id);
    }

    // User view own loans
    @GetMapping("/loan/my")
    public List<Loan> myLoans() {
        return lser.myLoans();
    }
}