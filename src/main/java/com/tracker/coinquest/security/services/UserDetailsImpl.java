package com.tracker.coinquest.security.services;

import com.tracker.coinquest.entities.Usuario;
import lombok.Getter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.Collections;

@Getter
public class UserDetailsImpl implements UserDetails {
	
	private Long id;
	private String email;
	private String password;
	
	// Constructor que reciba el usuario
	public UserDetailsImpl(Usuario user) {
			this.id = user.getId();
			this.email = user.getEmail();
			this.password = user.getPassword();
	}
	
	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
			
			// Aquí puedes añadir más roles si lo deseas
			return Collections.singleton(() -> "ROLE_USER");
	}
	
	@Override
	public  String getPassword() {
			return password;
	}
	
	@Override
	public String getUsername() {
			return email;
	}
	
	@Override
	public boolean isAccountNonExpired() {
			return true;
	}
	
	@Override
	public boolean isAccountNonLocked() {
			return true;
	}
	
	@Override
	public boolean isCredentialsNonExpired() {
			return true;
	}
	
	@Override
	public boolean isEnabled() {
			return true;
	}

}
