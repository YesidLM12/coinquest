package com.tracker.coinquest.services;

import com.tracker.coinquest.dto.LoginRequestDTO;
import com.tracker.coinquest.dto.RegistroRequestDTO;
import com.tracker.coinquest.entities.Gastos;
import com.tracker.coinquest.entities.Usuario;
import com.tracker.coinquest.mappers.UsuarioMapper;
import com.tracker.coinquest.repositories.UsuarioRepository;
import com.tracker.coinquest.utils.PasswordUtil;
import com.tracker.coinquest.utils.Validaciones;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UsuarioService {
	
	// Inyección de dependencias
	private final UsuarioRepository usuarioRepository;
	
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
	
	
	// Utilitario para autenticas usuario
	private Usuario autenticarUsuario(LoginRequestDTO dto) {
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
	
	// Actualizar usuario
	public Usuario actualizarUsuario(Long id, RegistroRequestDTO dto) {
		
		Validaciones.registroDTOValido(dto);
		
		Usuario usuarioExistente = usuarioRepository.findById(id)
						.orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado con ID: " + id));
		
		usuarioExistente.setNombre( dto.nombre() );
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
}
