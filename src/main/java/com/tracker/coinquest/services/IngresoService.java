package com.tracker.coinquest.services;

import com.tracker.coinquest.dto.IngresoRequestDto;
import com.tracker.coinquest.entities.Ingresos;
import com.tracker.coinquest.entities.Usuario;
import com.tracker.coinquest.exceptions.NotFoundException;
import com.tracker.coinquest.mappers.IngresoMapper;
import com.tracker.coinquest.repositories.IngresoRepository;
import com.tracker.coinquest.utils.Validaciones;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class IngresoService {

	// Inyección de dependencias
	private final IngresoRepository ingresoRepository;
	private final UsuarioService usuarioService;

	public Ingresos registrarIngresos(IngresoRequestDto dto) {
		// Validar el DTO del ingreso
		Validaciones.ingresoDtoValido(dto);

		// Crear una nueva entidad de ingreso a partir del DTO
		Ingresos ingreso = IngresoMapper.toEntity(dto);

		// Obtener el usuario autenticado
		Usuario usuario = usuarioService.getUsuarioAutenticado();

		// Asignar el ingreso al usuario
		ingreso.setUsuario(usuario);

		// Guardar el ingreso en la base de datos
		return ingresoRepository.save(ingreso);
	}

	public Ingresos editarIngreso(Long id, IngresoRequestDto dto) {
		// Obtener el usuario autenticado
		Usuario usuario = usuarioService.getUsuarioAutenticado();

		// Verificar que el ingreso exista en la base de datos
		Ingresos ingresoExistente = ingresoRepository.findById(id).orElseThrow(() -> new NotFoundException("Ingreso no encontrado con ID: " + id));

		// Verificar que el ingreso pertenece al usuario autenticado
		if (!ingresoExistente.getUsuario().getId().equals(usuario.getId())) {
			throw new RuntimeException("No tienes permiso para editar este ingreso");
		}

		// Actualizar los campos del ingreso existente
		ingresoExistente.setMonto(dto.monto());
		ingresoExistente.setDescripcion(dto.descripcion());

		// Guardar los cambios en la base de datos
		return ingresoRepository.save(ingresoExistente);
	}

	public List<Ingresos> obtenerTodosLosIngresos() {
		// Obtener el usuario autenticado
		Usuario usuario = usuarioService.getUsuarioAutenticado();

		// Obtener todos los ingresos del usuario
		return ingresoRepository.findAll().stream().filter(ingreso -> ingreso.getUsuario().getId().equals(usuario.getId())).collect(Collectors.toList());
	}

	public Ingresos obtenerIngresoPorId(Long id) {
		// obtener el usuario autenticado
		Usuario usuario = usuarioService.getUsuarioAutenticado();

		// Verificar que el gasto exista en la base de datos y retornarlo
		return ingresoRepository.findById(id).stream().filter(ingreso -> ingreso.getUsuario().getId().equals(usuario.getId())).findFirst().orElseThrow(() -> new NotFoundException("Ingreso no encontrado con ID: " + id));
	}

	public void eliminarIngreso(Long id) {
		// Obtener el usuario autenticado
		Usuario usuario = usuarioService.getUsuarioAutenticado();

		// Verificar que el ingreso exista en la base de datos
		Ingresos ingreso = ingresoRepository.findById(id).orElseThrow(() -> new NotFoundException("Ingreso no encontrado" + id));

		// Verificar que el gasto pertenece al usuario autenticado
		if (!ingreso.getUsuario().getId().equals(usuario.getId())) {
			throw new RuntimeException("No tienes permiso para eliminar este ingreso");
		}

		// Eliminar el ingreso
		ingresoRepository.delete(ingreso);
	}

	public List<Ingresos> filtrarPorFecha(LocalDate fecha) {
		// Obtener el usuario autenticado
		Usuario usuario = usuarioService.getUsuarioAutenticado();

		// Filtrar ingresos por fecha y usuario
		return ingresoRepository.findAll().stream().filter(ingresos -> ingresos.getFecha().isEqual(fecha) && ingresos.getUsuario().getId().equals(usuario.getId())).collect(Collectors.toList());
	}

	public List<Ingresos> filtrarPorRangoFechas(LocalDate fechaInicio, LocalDate fechaFin) {
		// Obtener el usuario autenticado
		Usuario usuario = usuarioService.getUsuarioAutenticado();

		// Filtrar por rango de fecha y usuario
		return ingresoRepository.findAll().stream().filter(ingresos -> !ingresos.getFecha().isBefore(fechaInicio) && !ingresos.getFecha().isAfter(fechaFin) && ingresos.getUsuario().getId().equals(usuario.getId())).collect(Collectors.toList());
	}
}
