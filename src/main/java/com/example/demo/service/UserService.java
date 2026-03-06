package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.apache.tomcat.util.net.openssl.ciphers.Authentication;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.Repository.UserRepository;
import com.example.demo.model.Login;
import com.example.demo.model.User;
import com.example.demo.security.CustomUserDetails;



@Service
public class UserService implements UserDetailsService{
	
	
	@Autowired
	private UserRepository repo;
	
	@Autowired
	private BCryptPasswordEncoder passwordEncoder;
	
	
	
	
	
	@Override
	public UserDetails loadUserByUsername(String email)
	        throws UsernameNotFoundException {

	    Optional<User> op = repo.findByEmail(email);

	    if (op.isPresent()) {

	        User user = op.get();

	        return new CustomUserDetails(
	                user.getId(),
	                user.getEmail(),
	                user.getPassword(),
	                List.of(new SimpleGrantedAuthority("ROLE_" + user.getRole()))
	        );
	    }

	    throw new UsernameNotFoundException("User not found");
	}
	
	public String add(User user)
	{
		Optional<User> op=repo.findByEmail(user.getEmail());
		if(op.isPresent())
		{
			return "user Present";
		}
		else
		{
			user.setPassword(passwordEncoder.encode(user.getPassword()));
			repo.save(user);
			return "user stored successfully;";
			
		}
	}
	
	
	

}
