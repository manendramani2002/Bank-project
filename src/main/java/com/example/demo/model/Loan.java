package com.example.demo.model;

import java.time.LocalDate;
import jakarta.persistence.*;

@Entity
public class Loan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private double amount;

    private String type; // HOME, PERSONAL, CAR

    private String status; // PENDING, APPROVED, REJECTED

    private LocalDate appliedDate;

    private Long userId;

    public Loan() {}

    public Loan(Long id, double amount, String type,
                String status, LocalDate appliedDate, Long userId) {
        this.id = id;
        this.amount = amount;
        this.type = type;
        this.status = status;
        this.appliedDate = appliedDate;
        this.userId = userId;
    }

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public LocalDate getAppliedDate() {
		return appliedDate;
	}

	public void setAppliedDate(LocalDate appliedDate) {
		this.appliedDate = appliedDate;
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

    // Getters and Setters
    // (Generate normally)
}