package com.example.demo.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.example.demo.service.UserService;

import com.example.demo.filter.JwtAuthFilter;


@EnableMethodSecurity
@Configuration
public class Config {

	
	@Bean
	public BCryptPasswordEncoder passwordEncoder() {
	    return new BCryptPasswordEncoder();
	}
	
	@Autowired
	private UserService ser;
	
	
	@Autowired
	private JwtAuthFilter jwtFilter;
	
	
	
	
	 @Bean
	    public AuthenticationProvider authenticationProvider() {

	        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
	        provider.setUserDetailsService(ser);
	        provider.setPasswordEncoder(passwordEncoder());

	        return provider;
	    }

	    // ✅ Authentication Manager
	    @Bean
	    public AuthenticationManager authenticationManager(
	            AuthenticationConfiguration config) throws Exception {

	        return config.getAuthenticationManager();
	    }
	    
	    
	    
	    
	    @Bean
	    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

	        http
	            .csrf(csrf -> csrf.disable())
	            .sessionManagement(session ->
	                session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
	            )
	            .authenticationProvider(authenticationProvider())
	            .authorizeHttpRequests(auth -> auth
	                .requestMatchers("/api/adduser", "/api/login").permitAll()
	                .anyRequest().authenticated()
	            )
	            .addFilterBefore(jwtFilter,
	                    UsernamePasswordAuthenticationFilter.class);

	        return http.build();
	    }
}
