package com.tracker.coinquest.security.services;

import com.tracker.coinquest.entities.Usuario;
import com.tracker.coinquest.repositories.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {
	
	@Autowired
	private UsuarioRepository repo;
	
	@Override
	public UserDetails loadUserByUsername(String email) {
			Usuario user = repo.findByEmail(email);
			
			if(user==null) {
					throw new UsernameNotFoundException("Usuario no encontrado");
			}
			
			return org.springframework.security.core.userdetails.User
							       .withUsername(user.getEmail())
							       .password(user.getPassword())
							       .authorities("ROLE_USER")
							       .build();
	}
}
