package com.tracker.coinquest.controllers;

import com.tracker.coinquest.dto.LoginRequestDTO;
import com.tracker.coinquest.dto.LoginResponseDTO;
import com.tracker.coinquest.dto.RegistroRequestDTO;
import com.tracker.coinquest.entities.Usuario;
import com.tracker.coinquest.security.jwt.JwtProvider;
import com.tracker.coinquest.services.UsuarioService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class UsuarioController {

	private final UsuarioService usuarioService;
	private final AuthenticationManager authenticationManager;
	private final JwtProvider jwtProvider;
	
	public UsuarioController(UsuarioService usuarioService, AuthenticationManager authenticationManager, JwtProvider jwtProvider) {
			this.usuarioService = usuarioService;
			this.authenticationManager = authenticationManager;
			this.jwtProvider = jwtProvider;
	}
	
	@PostMapping("/registro")
	public ResponseEntity<Void> registrarUsuario(@RequestBody RegistroRequestDTO dto) {
			Usuario usuario = usuarioService.registrarUsuario(dto);
			return ResponseEntity.ok().build();
	}
	
	@PostMapping("/login")
	public ResponseEntity<LoginResponseDTO> loginUsuario(@RequestBody LoginRequestDTO dto) {
			Authentication authentication = authenticationManager.authenticate(
							new UsernamePasswordAuthenticationToken(dto.email(), dto.password())
			);
			
			UserDetails user = (UserDetails) authentication.getPrincipal();
			String token = jwtProvider.generateToken(user);
			
			return ResponseEntity.ok(new LoginResponseDTO(token));
	}
	
	@PostMapping("/actualizar/{id}")
	public ResponseEntity<Usuario> actualizarUsuario(@RequestBody RegistroRequestDTO dto, @PathVariable Long id) {
			Usuario usuario = usuarioService.actualizarUsuario(id, dto);
			return ResponseEntity.ok(usuario);
	}
	
	@PostMapping("/cambiarContrasenia/{id}")
	public ResponseEntity<Usuario> cambiarContrasenia(@RequestBody RegistroRequestDTO dto, @PathVariable Long id){
			Usuario usuario = usuarioService.cambiarContrasenia(id, dto.password());
			return ResponseEntity.ok(usuario);
	}
	
}
