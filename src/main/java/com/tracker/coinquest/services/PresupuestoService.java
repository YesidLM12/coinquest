package com.tracker.coinquest.services;

import com.tracker.coinquest.dto.PresupuestoRequestDTO;
import com.tracker.coinquest.entities.LimitesPorCategoria;
import com.tracker.coinquest.entities.Presupuesto;
import com.tracker.coinquest.entities.Usuario;
import com.tracker.coinquest.mappers.PresupuestoMapper;
import com.tracker.coinquest.repositories.PresupuestoRepository;
import com.tracker.coinquest.utils.Validaciones;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PresupuestoService {
	
	private final PresupuestoRepository presupuestoRepository;
	private final UsuarioService usuarioService;
	
	public Presupuesto crearPresupuesto(PresupuestoRequestDTO dto) {
		Validaciones.presupuestoDTOValido(dto);
		
		// Crear una nueva entidad de presupuesto a partir del DTO
		Presupuesto presupuesto = PresupuestoMapper.toEntity(dto);
		
		// Validar que el usuario esté autenticado
		Usuario usuario = usuarioService.getUsuarioAutenticado();
		
		// Asignar el usuario al presupuesto
		presupuesto.setUsuario(usuario);
		
		// Asignar limites por categoria
		dto.limitesPorCategoria().forEach(presupuesto::addLimitePorCategoria); // method reference
		
		// Guardar el presupuesto en la base de datos
		return presupuestoRepository.save(presupuesto);
	}
	
	public Presupuesto editarPresupuesto(PresupuestoRequestDTO dto, Long id) {
		// Obtener el usuario autenticado
		Usuario usuario = usuarioService.getUsuarioAutenticado();
		
		// Verificar que el presupuesto exista en la base de datos
		Presupuesto presupuestoExistente = presupuestoRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Presupuesto no encontrado con ID: " + id));
		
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
	
	// todo ==> implementar generar alertas
}
