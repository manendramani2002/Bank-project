package com.example.demo.utils;

import java.security.Key;
import java.util.Date;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;


@Component 
public class JwtUtils {
	
	private static final String SECRET = 
	        "YN8zGfsX3RtVuP9aLg72mLwsKTqBcvRaHd7y9zVjxL2HEZ6dUx1QfwWpTxgDkpEz";

	 private Key getSigningKey() {
	        return Keys.hmacShaKeyFor(SECRET.getBytes());
	    }

	    // ✅ Generate Token
	    public String generateToken(String email, String role, Long id) {

	        return Jwts.builder()
	                .setSubject(email)
	                .claim("role", role)
	                .claim("id", id)
	                .setIssuedAt(new Date())
	                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60)) // 1 hour
	                .signWith(getSigningKey(), SignatureAlgorithm.HS256)
	                .compact();
	    }
	    
	    
	    public boolean validateToken(String token) {
	        try {
	            Jwts.parserBuilder()
	                .setSigningKey(getSigningKey())
	                .build()
	                .parseClaimsJws(token);
	            return true;
	        } catch (JwtException e) {
	            return false;
	        }
	    }

	    public String extractEmail(String token) {
	        return Jwts.parserBuilder()
	                .setSigningKey(getSigningKey())
	                .build()
	                .parseClaimsJws(token)
	                .getBody()
	                .getSubject();
	    }

}
