package com.tracker.coinquest.security.jwt;

import io.jsonwebtoken.Claims;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtFilter  extends OncePerRequestFilter {
	
	@Autowired
	private JwtProvider jwtProvider;
	
	@Autowired
	private UserDetailsService userDetailsService;

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
			// Captura el token de la cabecera (Authorization)
		String authHeader = request.getHeader("Authorization");
		
		// Valida el token
		if (authHeader != null && authHeader.startsWith("Bearer ")) {
				String token = authHeader.substring(7);
				
				try {
						String username = jwtProvider.extractUsername(token);
						
						if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
								
								UserDetails userDetails = userDetailsService.loadUserByUsername(username);
								
								boolean valid = jwtProvider.isTokenValid(token, userDetails);
								
								if (valid) {
										
										// Extrae userId del token
										Claims claims = jwtProvider.extractClaims(token);
										Long userId = claims.get("userId", Long.class);
										
										// Lo pone en request y en SecurityContext
										request.setAttribute("userId", userId);
										
										UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(userDetails,null,userDetails.getAuthorities());
										
										authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
										
										SecurityContext context = SecurityContextHolder.createEmptyContext();
										context.setAuthentication(authToken);
										SecurityContextHolder.setContext(context);
								}
						}
				} catch (Exception e) {
						e.printStackTrace();
				}
		}
		filterChain.doFilter(request, response);
	}
}
