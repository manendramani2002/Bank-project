package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Login;
import com.example.demo.model.User;
import com.example.demo.service.AuthService;
import com.example.demo.service.UserService;

@RequestMapping("/api")
@RestController
public class UserController {
	
	@Autowired
	private UserService ser;
	
	
	@Autowired
	private AuthService aser;
	
	
	@PostMapping("/adduser")
	public String register(@RequestBody User user)
	{
		String res=ser.add(user);
		return res;
	}
	
	@PostMapping("/login")
	public String login(@RequestBody Login login)
	{
		String res=aser.login(login);
		return res;
	}
	

}
