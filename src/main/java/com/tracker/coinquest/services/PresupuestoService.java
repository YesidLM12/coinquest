package com.tracker.coinquest.services;

import com.tracker.coinquest.dto.PresupuestoDTO;
import com.tracker.coinquest.entities.Presupuesto;
import com.tracker.coinquest.entities.Usuario;
import com.tracker.coinquest.exceptions.NotFoundException;
import com.tracker.coinquest.mappers.PresupuestoMapper;
import com.tracker.coinquest.repositories.PresupuestoRepository;
import com.tracker.coinquest.utils.Validaciones;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PresupuestoService {
	
	private final PresupuestoRepository presupuestoRepository;
	private final UsuarioService usuarioService;
	
	public Presupuesto crearPresupuesto(PresupuestoDTO dto) {
		Validaciones.presupuestoDTOValido(dto);
		
		// Crear una nueva entidad de presupuesto a partir del DTO
		Presupuesto presupuesto = PresupuestoMapper.toEntity(dto);
		
		// Validar que el usuario esté autenticado
		Usuario usuario = usuarioService.getUsuarioAutenticado();
		
		// Asignar el usuario al presupuesto
		presupuesto.setUsuario(usuario);
		
		// Asignar limites por categoria
		presupuesto.getLimitesPorCategoria().forEach(limite -> {
			limite.setPresupuesto(presupuesto);
		});
		
		// Guardar el presupuesto en la base de datos
		return presupuestoRepository.save(presupuesto);
	}
	
	public Presupuesto editarPresupuesto(PresupuestoDTO dto, Long id) {
		// Obtener el usuario autenticado
		Usuario usuario = usuarioService.getUsuarioAutenticado();
		
		// Verificar que el presupuesto exista en la base de datos
		Presupuesto presupuestoExistente = presupuestoRepository.findById(id).orElseThrow(() -> new NotFoundException("Presupuesto no encontrado con ID: " + id));
		
		// Verificar que el presupuesto pertenece al usuario autenticado
		if (!presupuestoExistente.getUsuario().getId().equals(usuario.getId())) {
			throw new SecurityException("No tienes permiso para editar este presupuesto");
		}
		
		// Editar los datos del presupuesto
		presupuestoExistente.setMes(dto.mes());
		presupuestoExistente.setAnio(dto.anio());
		presupuestoExistente.setMontoTotal(dto.montoTotal());
		presupuestoExistente.setLimitesPorCategoria(dto.limitesPorCategoria());
		
		// Guardar los nuevos datos en la base de datos sin crear otro presupuesto
		return presupuestoRepository.save(presupuestoExistente);
	}
	
	public List<Presupuesto> getPresupuesto() {
		// Obtener el usuario autenticado
		Usuario usuario = usuarioService.getUsuarioAutenticado();
		
		// Obtener el presupuesto del usuario autenticado
		return presupuestoRepository.findAll().stream().filter(presupuesto -> presupuesto.getUsuario().getId().equals(usuario.getId())).toList();
	}
	
	// todo ==> implementar generar alertas
}
