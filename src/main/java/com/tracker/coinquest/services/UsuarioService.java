package com.tracker.coinquest.services;

import com.tracker.coinquest.dto.LoginRequestDTO;
import com.tracker.coinquest.dto.RegistroRequestDTO;
import com.tracker.coinquest.entities.Usuario;
import com.tracker.coinquest.mappers.UsuarioMapper;
import com.tracker.coinquest.repositories.UsuarioRepository;
import com.tracker.coinquest.utils.PasswordUtil;
import com.tracker.coinquest.utils.Validaciones;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {
	
	// Inyección de dependencias
	private static UsuarioRepository usuarioRepository;
	private static  HttpServletRequest request;
	
	// constructor
	public UsuarioService(UsuarioRepository usuarioRepository, HttpServletRequest request) {
		UsuarioService.usuarioRepository = usuarioRepository;
		UsuarioService.request = request;
	}

	// Registrar usuario
	public Usuario registrarUsuario(RegistroRequestDTO dto) {
		
		Validaciones.registroDTOValido(dto);
		
		Usuario usuarioExistente = usuarioRepository.findByEmail(dto.email());
		if (usuarioExistente != null) {
				throw new IllegalArgumentException("El usuario ya existe en el sistema");
		}
		
		Usuario usuario = UsuarioMapper.toEntity(dto);
		
		return usuarioRepository.save( usuario );
	}
	
	// Actualizar usuario
	public Usuario actualizarUsuario(Long id, RegistroRequestDTO dto) {
		
		Validaciones.registroDTOValido(dto);
		
		Usuario usuarioExistente = usuarioRepository.findById(id)
						.orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado con ID: " + id));
		
		usuarioExistente.setUsername( dto.username() );
		usuarioExistente.setEmail( dto.email() );
		usuarioExistente.setPassword( PasswordUtil.hashPassword(dto.password()) );
		usuarioExistente.setMoneda( dto.moneda() );
		
		return usuarioRepository.save( usuarioExistente );
		
	}
	
	// Cambio de contraseña
	public Usuario cambiarContrasenia(Long id, String nuevaPassword) {
		
		Validaciones.passwordValida(nuevaPassword);
		
		Usuario usuarioExistente = usuarioRepository.findById(id)
						.orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado con ID: " + id));
		
		usuarioExistente.setPassword( PasswordUtil.hashPassword(nuevaPassword) );
		
		return usuarioRepository.save( usuarioExistente );
		
	}

	// Valida que el usuario esté autenticado
	public Usuario getUsuarioAutenticado() {
		Object userId = request.getAttribute("userId");
		
		if(userId == null) {
				throw new IllegalArgumentException("Usuario no autenticado");
		}
		
		return usuarioRepository.findById((Long) userId)
						       .orElseThrow(() -> new RuntimeException("Usuario no existe"));
	}

	// Utilitario para autenticas usuario
	public  Usuario autenticarUsuario(LoginRequestDTO dto) {
		Usuario usuario = usuarioRepository.findAll()
						                  .stream()
						                  .filter(u -> u.getEmail().equals(dto.email()))
						                  .findFirst()
						                  .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado con el email proporcionado"));
		
		if (!PasswordUtil.checkPassword(dto.password(), usuario.getPassword())) {
				throw new IllegalArgumentException("Contraseña incorrecta");
		}
		
		return usuario;
	}
}
