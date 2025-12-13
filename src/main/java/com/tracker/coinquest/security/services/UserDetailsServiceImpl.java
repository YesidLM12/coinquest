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

	/*
	* Esta clase es la que va a permitir cargar
	* el usuario por el email para luego devolver
	* una instancia de UserDetailsServiceImpl
	*/
	
	@Autowired
	private UsuarioRepository repo;
	
	@Override
	public UserDetails loadUserByUsername(String email) throws  UsernameNotFoundException {
			
			// Buscar el usuario en la base de datos
			Usuario user = repo.findByEmail(email);
			
			if(user==null) {
					throw new UsernameNotFoundException("Usuario no encontrado");
			}
			
			// Devuelve una instancia de UserDetails personalizada
			return new UserDetailsImpl(user);
	}
}
