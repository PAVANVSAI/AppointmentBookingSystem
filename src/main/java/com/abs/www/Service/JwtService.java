package com.abs.www.Service;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {
	@Value("${application.security.jwt.secret-key}")
	private String secretToken;
	@Value("${application.security.jwt.expiration}")
	private long jwtExpiration;
	private SecretKey getSigningKey() {
		byte[] keyBytes=Decoders.BASE64.decode(secretToken);
		return Keys.hmacShaKeyFor(keyBytes);
	}
	public String generateToken(String email,String role) {
		Map<String, Object> extraClaims = new HashMap<>();
		extraClaims.put("role", role);
		return Jwts.builder()
				.claims(extraClaims)
				.subject(email)
				.issuedAt(new Date())
				.expiration(new Date(System.currentTimeMillis()+jwtExpiration))
				.signWith(getSigningKey())
				.compact();
				
	}
	public String extractEmail(String token) {
		return extractAllClaims(token).getSubject();
	}
	public String extractRole(String token) {
        return extractAllClaims(token).get("role", String.class);
    }
	public Claims extractAllClaims(String token) {
		return Jwts.parser()
				.verifyWith(getSigningKey())
				.build()
				.parseSignedClaims(token)
				.getPayload();
	}
	public boolean isTokenValid(String token,String email) {
		String tokenEmail=extractEmail(token);
		return tokenEmail.equals(email) && extractAllClaims(token).getExpiration().after(new Date());
	}
}
