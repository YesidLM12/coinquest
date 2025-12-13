package com.tracker.coinquest.security.jwt;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;

@Component
public class JwtProvider {
	
	@Autowired
	private JwtProperties jwtProperties;
	
	private Key getSigningKey(){
			return Keys.hmacShaKeyFor(jwtProperties.getSecret().getBytes(StandardCharsets.UTF_8));
	}
	
	// Generar token
	public String generateToken(UserDetails userDetails){
			
			Date now = new Date();
			Date expiry = new Date(now.getTime() + jwtProperties.getExpiration());
			
			return Jwts.builder()
							       .setSubject(userDetails.getUsername())
							       .setIssuedAt(now)
							       .setExpiration(expiry)
							       .signWith(getSigningKey(), SignatureAlgorithm.HS256)
							       .compact();
	}
	
	// Extraer username (email)
	public String extractUsername(String token){
			return extractClaims(token).getSubject();
	}
	
	// Validar token
	public boolean isTokenValid(String token, UserDetails userDetails){
			String username = extractUsername(token);
			return username.equals(userDetails.getUsername()) && !isTokenExpired(token);
	}
	
	private boolean isTokenExpired(String token){
			return extractClaims(token).getExpiration().before(new Date());
	}
	
	private Claims extractClaims(String token){
			return Jwts.parserBuilder()
							       .setSigningKey(getSigningKey())
							       .build()
							       .parseClaimsJws(token)
							       .getBody();
	}
}
