package com.example.demo.model;
import jakarta.persistence.*;


@Entity
public class Account {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	private Long userId;
	private Long accNum;
	private double balance=20000;
	
	public Account()
	{
		
	}

	public Account(Long id, Long userId, Long accNum, double balance) {
		super();
		this.id = id;
		this.userId = userId;
		this.accNum = accNum;
		this.balance = balance;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public Long getAccNum() {
		return accNum;
	}

	public void setAccNum(Long accNum) {
		this.accNum = accNum;
	}

	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}
}
