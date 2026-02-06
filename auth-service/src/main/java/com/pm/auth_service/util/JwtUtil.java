package com.pm.auth_service.util;

import java.security.NoSuchAlgorithmException;
import java.security.SignatureException;
import java.util.Base64;
import java.util.Date;

import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
@Component
public class JwtUtil {
	private String secretKey;
	
	public JwtUtil() {
	try {
		KeyGenerator keyGenerator=KeyGenerator.getInstance("HmacSha256");
		SecretKey key = keyGenerator.generateKey();
		secretKey=Base64.getEncoder().encodeToString(key.getEncoded());
	} catch (NoSuchAlgorithmException e) {
		
		e.printStackTrace();
	}
	
	
	}
	
	
	
	
	public String generateToken(String email,String role) {
		return Jwts.builder()
				.subject(email)
				.claim("role", role)
				.issuedAt( new Date(System.currentTimeMillis()))
				.expiration(new Date(System.currentTimeMillis()+1000*60*5))
				.signWith(getKey())
				.compact();
	}




	private SecretKey getKey() {
		byte[] keyBytes=Base64.getDecoder().decode(secretKey);
		return Keys.hmacShaKeyFor(keyBytes);
	}




	public void validate(String token) {
		try{Jwts.parser()
		.verifyWith(getKey())
		.build()
		.parseSignedClaims(token);
		}
		catch(JwtException e)
		{
			throw new JwtException("invalid jwt");
		}
	}

}
