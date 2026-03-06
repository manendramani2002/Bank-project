package com.example.demo.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.model.Transfer;
import com.example.demo.service.TransferService;

@RestController
public class TransferController {

    @Autowired
    private TransferService ser;

    @PostMapping("/transfer")
    public String transfer(@RequestBody Transfer trans,
                           @RequestHeader("Idempotency-Key") String key) {

        return ser.send(trans, key);
    }

    @GetMapping("/getmini")
    public List<Transfer> mini() {
        return ser.getMini();
    }
}