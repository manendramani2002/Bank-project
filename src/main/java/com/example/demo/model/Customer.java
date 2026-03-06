package com.example.demo.model;
import jakarta.persistence.*;

@Entity
public class Customer {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	private String fullName;
	private Long userId;
	private String adhar;
	private String Kyc="Pending";
	
	
	public Customer()
	{
		
	}
	public Customer(Long id, String fullName, Long userId, String adhar) {
		super();
		this.id = id;
		this.fullName = fullName;
		this.userId = userId;
		this.adhar = adhar;
		
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getFullName() {
		return fullName;
	}
	public void setFullName(String fullName) {
		this.fullName = fullName;
	}
	public Long getUserId() {
		return userId;
	}
	public void setUserId(Long userId) {
		this.userId = userId;
	}
	public String getAdhar() {
		return adhar;
	}
	public void setAdhar(String adhar) {
		this.adhar = adhar;
	}
	public String getKyc() {
		return Kyc;
	}
	public void setKyc(String kyc) {
		Kyc = kyc;
	}

}
