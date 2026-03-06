package com.example.demo.model;

import java.time.LocalDate;
import java.time.LocalTime;
import jakarta.persistence.*;

@Entity
public class Transfer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long fromAcc;
    private Long toAcc;
    private double amount;

    private LocalDate date;
    private LocalTime time;
    private Long userId;

    // ✅ Idempotency Reference
    @Column(unique = true)
    private String reference;

    public Transfer() {}

    public Transfer(Long id, Long fromAcc, Long toAcc,
                    double amount, LocalDate date,
                    LocalTime time, Long userId, String reference) {
        this.id = id;
        this.fromAcc = fromAcc;
        this.toAcc = toAcc;
        this.amount = amount;
        this.date = date;
        this.time = time;
        this.userId = userId;
        this.reference = reference;
    }

    // Getters & Setters

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getFromAcc() { return fromAcc; }
    public void setFromAcc(Long fromAcc) { this.fromAcc = fromAcc; }

    public Long getToAcc() { return toAcc; }
    public void setToAcc(Long toAcc) { this.toAcc = toAcc; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public LocalTime getTime() { return time; }
    public void setTime(LocalTime time) { this.time = time; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public String getReference() { return reference; }
    public void setReference(String reference) { this.reference = reference; }
}