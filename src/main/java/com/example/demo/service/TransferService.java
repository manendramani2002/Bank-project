package com.example.demo.service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.example.demo.Repository.AccountRepository;
import com.example.demo.Repository.TransferRepository;
import com.example.demo.model.Account;
import com.example.demo.model.Transfer;
import com.example.demo.security.CustomUserDetails;

import jakarta.transaction.Transactional;

@Service
public class TransferService {

    @Autowired
    private AccountRepository repo;

    @Autowired
    private TransferRepository trepo;

    @Transactional
    public String send(Transfer trans, String key) {

        // ✅ 1️⃣ Idempotency check FIRST
        Optional<Transfer> existing = trepo.findByReference(key);
        if (existing.isPresent()) {
            return "Transaction already processed";
        }

        // ✅ 2️⃣ Get logged-in user
        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        CustomUserDetails userDetails =
                (CustomUserDetails) authentication.getPrincipal();

        Long userId = userDetails.getId();

        // ✅ 3️⃣ Get sender account (LOCKED)
        Optional<Account> op = repo.findByUserId(userId);

        if (op.isEmpty()) {
            return "Sender account not found";
        }

        Account fromAcc = op.get();

        // Security check
//        if (!fromAcc.getAccNum().equals(trans.getFromAcc())) {
//            return "Invalid sender account";
//        }

        // ✅ 4️⃣ Check balance
        if (fromAcc.getBalance() < trans.getAmount()) {
            return "Insufficient balance";
        }

        // ✅ 5️⃣ Get receiver account (LOCKED)
        Optional<Account> opt = repo.findByAccNum(trans.getToAcc());

        if (opt.isEmpty()) {
            return "Receiver account not found";
        }

        Account toAcc = opt.get();

        if (fromAcc.getAccNum().equals(toAcc.getAccNum())) {
            return "Cannot transfer to same account";
        }

        // ✅ 6️⃣ Perform transfer
        fromAcc.setBalance(fromAcc.getBalance() - trans.getAmount());
        toAcc.setBalance(toAcc.getBalance() + trans.getAmount());

        // ✅ 7️⃣ Set transfer details
        trans.setDate(LocalDate.now());
        trans.setTime(LocalTime.now());
        trans.setUserId(userId);
        trans.setReference(key);

        // ✅ 8️⃣ Save everything
        repo.save(fromAcc);
        repo.save(toAcc);
        trepo.save(trans);

        return "Money sent successfully";
    }

    public List<Transfer> getMini() {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        CustomUserDetails userDetails =
                (CustomUserDetails) authentication.getPrincipal();

        Long userId = userDetails.getId();

        return trepo.findByUserId(userId);
    }
}