package com.tracker.coinquest.security.jwt;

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
		
		String authHeader = request.getHeader("Authorization");
		
		if (authHeader != null && authHeader.startsWith("Bearer ")) {
				String token = authHeader.substring(7);
				
				try {
						String username = jwtProvider.extractUsername(token);
						
						if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
								
								UserDetails userDetails = userDetailsService.loadUserByUsername(username);
								
								boolean valid = jwtProvider.isTokenValid(token, userDetails);
								
								if (valid) {
										UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(userDetails,null,userDetails.getAuthorities());
										
										authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
										
										SecurityContext context = SecurityContextHolder.createEmptyContext();
										context.setAuthentication(authToken);
										SecurityContextHolder.setContext(context);
								}
						}
				} catch (Exception e) {
						// IMPORTANTE: no rompas la request 1qa2esw34dr
						e.printStackTrace();
				}
		}
		filterChain.doFilter(request, response);
	}
}
