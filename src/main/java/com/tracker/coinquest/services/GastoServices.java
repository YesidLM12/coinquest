package com.tracker.coinquest.services;

import com.tracker.coinquest.dto.GastoRequestDTO;
import com.tracker.coinquest.entities.Gastos;
import com.tracker.coinquest.entities.Usuario;
import com.tracker.coinquest.repositories.GastoRepository;
import com.tracker.coinquest.repositories.UsuarioRepository;
import com.tracker.coinquest.utils.Categoria;
import com.tracker.coinquest.utils.Validaciones;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class GastoServices {
	
	// Inyección de dependencia del repositorio de gastos
	private final GastoRepository gastoRepository;
	private final UsuarioService usuarioService;
	
	public Gastos registrarGasto(GastoRequestDTO dto) {
			
		// validar si el usuario esta autenticado
		Usuario usuario = usuarioService.getUsuarioAutenticado();
		
		// Validar el DTO del gasto
		Validaciones.gastoDTOValido(dto);
		
		// Crear una nueva entidad de gasto a partir del DTO
		Gastos gasto = Gastos.builder()
				.monto(dto.monto())
				.fecha(dto.fecha())
				.categoria(dto.categoria())
				.descripcion(dto.descripcion())
				.build();
		
		usuario.addGasto(gasto);
			
		// Guardar el gasto en la base de datos
		return gastoRepository.save(gasto);
	}
	
	public Gastos editarGasto(Long id, GastoRequestDTO dto) {
			
			// validar si el usuario esta autenticado
			usuarioService.getUsuarioAutenticado();
			
		// Validar el DTO del gasto
		Validaciones.gastoDTOValido(dto);
		
		// Buscar el gasto existente por su ID
		Gastos gastoExistente = gastoRepository.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("Gasto no encontrado con ID: " + id));
		
		// Actualizar los campos del gasto existente
		gastoExistente.setMonto(dto.monto());
		gastoExistente.setFecha(dto.fecha());
		gastoExistente.setCategoria(dto.categoria());
		gastoExistente.setDescripcion(dto.descripcion());
		
		// Guardar los cambios en la base de datos
		return gastoRepository.save(gastoExistente);
	}
	
	public void eliminarGasto(long id) {
			
			// validar si el usuario esta autenticado
			usuarioService.getUsuarioAutenticado();
		
		 if (!gastoRepository.existsById(id)) {
			 throw new IllegalArgumentException("Gasto no encontrado con ID: " + id);
		 }
		 gastoRepository.deleteById(id);
		 
	}
	
	public List<Gastos> filtrarPorFecha(LocalDate fecha) {
			
			// validar si el usuario esta autenticado
			usuarioService.getUsuarioAutenticado();
		 return gastoRepository.findByFecha(fecha);
	}
	
	public List<Gastos> filtrarPorRangoFechas(LocalDate fechaInicio, LocalDate fechaFin) {
		 return gastoRepository.findAll().stream()
				 .filter(gasto -> !gasto.getFecha().isBefore(fechaInicio) && !gasto.getFecha().isAfter(fechaFin))
				 .collect(Collectors.toList());
	}
	
	public List<Gastos> filtrarGastosPorCategoria(Categoria categoria) {
		 return gastoRepository.findAll().stream()
				 .filter(gasto -> gasto.getCategoria() == categoria)
				 .collect(Collectors.toList());
	}
	
	public List<Gastos> filtrarGastosPorRangoFechasYCategoria(LocalDate fechaInicio, LocalDate fechaFin, Categoria categoria) {
		 return gastoRepository.findAll().stream()
				 .filter(gasto -> !gasto.getFecha().isBefore(fechaInicio) && !gasto.getFecha().isAfter(fechaFin))
				 .filter(gasto -> gasto.getCategoria() == categoria)
				 .collect(Collectors.toList());
	}
	
	public List<Gastos> obtenerTodosLosGastos() {
			// validar si el usuario esta autenticado
			usuarioService.getUsuarioAutenticado();
		 return gastoRepository.findAll();
	}

public Gastos obtenerGastoPorId(Long id) {
		 return gastoRepository.findById(id)
		.orElseThrow(() -> new IllegalArgumentException("Gasto no encontrado con ID: " + id));
}

// todo ==> calcular impacto en gamificación
}
