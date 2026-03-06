package com.example.demo.service;

import java.time.LocalDate;
import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.example.demo.Repository.AccountRepository;
import com.example.demo.Repository.LoanRepository;
import com.example.demo.model.Account;
import com.example.demo.model.Loan;
import com.example.demo.security.CustomUserDetails;

import jakarta.transaction.Transactional;

@Service
public class LoanService {

    @Autowired
    private LoanRepository lrepo;

    @Autowired
    private AccountRepository arepo;

    // ✅ Apply Loan
    public String applyLoan(Loan loan) {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        CustomUserDetails userDetails =
                (CustomUserDetails) authentication.getPrincipal();

        Long userId = userDetails.getId();

        loan.setUserId(userId);
        loan.setStatus("PENDING");
        loan.setAppliedDate(LocalDate.now());

        lrepo.save(loan);

        return "Loan application submitted successfully";
    }

    // ✅ Approve Loan (Admin)
    @Transactional
    public String approveLoan(Long loanId) {

        Optional<Loan> opt = lrepo.findById(loanId);

        if (opt.isEmpty()) {
            return "Loan not found";
        }

        Loan loan = opt.get();

        if (!loan.getStatus().equals("PENDING")) {
            return "Loan already processed";
        }

        // Get user's account
        Optional<Account> op = arepo.findByUserId(loan.getUserId());

        if (op.isEmpty()) {
            return "User account not found";
        }

        Account acc = op.get();

        // Credit loan amount
        acc.setBalance(acc.getBalance() + loan.getAmount());

        loan.setStatus("APPROVED");

        arepo.save(acc);
        lrepo.save(loan);

        return "Loan approved and amount credited";
    }

    // ✅ Reject Loan
    public String rejectLoan(Long loanId) {

        Optional<Loan> opt = lrepo.findById(loanId);

        if (opt.isEmpty()) {
            return "Loan not found";
        }

        Loan loan = opt.get();

        if (!loan.getStatus().equals("PENDING")) {
            return "Loan already processed";
        }

        loan.setStatus("REJECTED");

        lrepo.save(loan);

        return "Loan rejected";
    }

    // ✅ View My Loans
    public List<Loan> myLoans() {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        CustomUserDetails userDetails =
                (CustomUserDetails) authentication.getPrincipal();

        Long userId = userDetails.getId();

        return lrepo.findByUserId(userId);
    }
}