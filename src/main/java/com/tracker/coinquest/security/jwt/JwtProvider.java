package com.tracker.coinquest.security.jwt;

import com.tracker.coinquest.security.services.UserDetailsImpl;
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
			
			// Recibe usuario
			UserDetailsImpl user = (UserDetailsImpl) userDetails;
			
			Date now = new Date();
			Date expiry = new Date(now.getTime() + jwtProperties.getExpiration());
			
			// Crea JWT con username + userId
			// Devuelve token firmado
			return Jwts.builder()
							       .setSubject(userDetails.getUsername())
							       .claim("userId",user.getId())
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
	
	public Claims extractClaims(String token){
			return Jwts.parserBuilder()
							       .setSigningKey(getSigningKey())
							       .build()
							       .parseClaimsJws(token)
							       .getBody();
	}
}
