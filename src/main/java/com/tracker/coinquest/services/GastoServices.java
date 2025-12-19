package com.tracker.coinquest.services;

import com.tracker.coinquest.dto.GastoRequestDTO;
import com.tracker.coinquest.entities.Gastos;
import com.tracker.coinquest.entities.Presupuesto;
import com.tracker.coinquest.entities.Usuario;
import com.tracker.coinquest.exceptions.AccessDeniedException;
import com.tracker.coinquest.exceptions.NotFoundException;
import com.tracker.coinquest.exceptions.ValidationException;
import com.tracker.coinquest.repositories.GastoRepository;
import com.tracker.coinquest.utils.Categoria;
import com.tracker.coinquest.utils.Validaciones;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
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
		// Validar el DTO del gasto
		Validaciones.gastoDTOValido(dto);
		
		// Crear una nueva entidad de gasto a partir del DTO
		Gastos gasto = Gastos.builder().monto(dto.monto()).fecha(dto.fecha()).categoria(dto.categoria()).descripcion(dto.descripcion()).build();
		
		// validar si el usuario esta autenticado
		Usuario usuario = usuarioService.getUsuarioAutenticado();
		
		// Asignar el usuario al gasto
		gasto.setUsuario(usuario);
		
		// Obtener el presupuesto del usuario
		Presupuesto presupuesto = usuario.getPresupuesto();
		
		// Obtener los límites por categoria del presupuesto
		presupuesto.getLimitesPorCategoria().stream().filter(limite -> limite.getCategoria().equals(gasto.getCategoria())).findFirst().ifPresent(limite -> {
			// Calcular el nuevo monto consumido
			BigDecimal nuevoTotal = limite.getMontoConsumido().add(gasto.getMonto());
			
			// Validar que no se exceda el monto definido por el presupuesto
			if (nuevoTotal.compareTo(limite.getLimite()) > 0) {
				throw new ValidationException("El gasto excede el limite definido para la categoria: " + limite.getCategoria());
			}
			limite.setMontoConsumido(nuevoTotal);
		});
		
		// Guardar el gasto en la base de datos
		return gastoRepository.save(gasto);
	}
	
	public Gastos editarGasto(Long id, GastoRequestDTO dto) {
		// Obtener el usuario autenticado
		Usuario usuario = usuarioService.getUsuarioAutenticado();
		
		// Verificar que el gasto exista en la base de datos
		Gastos gastoExistente = gastoRepository.findById(id).orElseThrow(() -> new NotFoundException("Gasto no encontrado con ID: " + id));
		
		// verificar que el gasto pertenece al usuario autenticado
		if (!gastoExistente.getUsuario().getId().equals(usuario.getId())) {
			throw new AccessDeniedException("No tienes permiso para editar este gasto");
		}
		
		// Actualizar los campos del gasto existente
		gastoExistente.setMonto(dto.monto());
		gastoExistente.setFecha(dto.fecha());
		gastoExistente.setCategoria(dto.categoria());
		gastoExistente.setDescripcion(dto.descripcion());
		
		// Guardar los cambios en la base de datos
		return gastoRepository.save(gastoExistente);
	}
	
	public void eliminarGasto(long id) {
		// Obtener usuario autenticado
		Usuario usuario = usuarioService.getUsuarioAutenticado();
		
		// Verificar que el gasto exista en la base de datos
		Gastos gasto = gastoRepository.findById(id).orElseThrow(() -> new NotFoundException("Gasto no encontrado con ID: " + id));
		
		// Verificar que el gasto pertenece al usuario autenticado
		if (!gasto.getUsuario().getId().equals(usuario.getId())) {
			throw new AccessDeniedException("No tienes permiso para eliminar este gasto");
		}

		// Eliminar el gasto
		gastoRepository.delete(gasto);
	}
	
	public List<Gastos> filtrarPorFecha(LocalDate fecha) {
		// Obtener el usuario autenticado
		Usuario usuario = usuarioService.getUsuarioAutenticado();
		
		// Filtrar gastos por fecha y usuarios
		return gastoRepository.findAll().stream().filter(g -> g.getFecha().isEqual(fecha) && g.getUsuario().getId().equals(usuario.getId())).collect(Collectors.toList());
	}
	
	public List<Gastos> filtrarPorRangoFechas(LocalDate fechaInicio, LocalDate fechaFin) {
		// Obtener el usuario autenticado
		Usuario usuario = usuarioService.getUsuarioAutenticado();
		
		// Filtrar gastos por rango de fechas y usuarios
		return gastoRepository.findAll().stream().filter(gasto -> !gasto.getFecha().isBefore(fechaInicio) && !gasto.getFecha().isAfter(fechaFin) && gasto.getUsuario().getId().equals(usuario.getId())).toList();
	}
	
	public List<Gastos> filtrarGastosPorCategoria(Categoria categoria) {
		// Obtener el usuario autenticado
		Usuario usuario = usuarioService.getUsuarioAutenticado();
		
		// Filtrar gastos por categoria y usuario
		return gastoRepository.findAll().stream().filter(gasto -> gasto.getCategoria() == categoria).filter(gasto -> gasto.getUsuario().getId().equals(usuario.getId())).collect(Collectors.toList());
	}
	
	public List<Gastos> filtrarGastosPorRangoFechasYCategoria(LocalDate fechaInicio, LocalDate fechaFin, Categoria categoria) {
		// Obtener el usuario autenticado
		Usuario usuario = usuarioService.getUsuarioAutenticado();
		
		// Filtrar gastos por rango de fechas y categoria y usuario
		return gastoRepository.findAll().stream().filter(gasto -> !gasto.getFecha().isBefore(fechaInicio) && !gasto.getFecha().isAfter(fechaFin)).filter(gasto -> gasto.getCategoria() == categoria).filter(gasto -> gasto.getUsuario().getId().equals(usuario.getId())).collect(Collectors.toList());
	}
	
	public List<Gastos> obtenerTodosLosGastos() {
		// Obtener el usuario autenticado
		Usuario usuario = usuarioService.getUsuarioAutenticado();
		
		// Filtrar gastos por usuario
		return gastoRepository.findAll().stream().filter(gastos -> gastos.getUsuario().getId().equals(usuario.getId())).collect(Collectors.toList());
	}
	
	public Gastos obtenerGastoPorId(Long id) {
		// Obtener el usuario autenticado
		Usuario usuario = usuarioService.getUsuarioAutenticado();
		
		// Verificar que el gasto exista en la base de datos
		return gastoRepository.findById(id).stream().filter(gasto -> gasto.getUsuario().getId().equals(usuario.getId())).findFirst().orElseThrow(() -> new NotFoundException("Gasto no encontrado con ID: " + id));
	}
	
	// todo ==> calcular impacto en gamificación
}
