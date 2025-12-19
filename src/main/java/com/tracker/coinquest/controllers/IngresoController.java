package com.tracker.coinquest.controllers;

import com.tracker.coinquest.dto.IngresoRequestDto;
import com.tracker.coinquest.entities.Ingresos;
import com.tracker.coinquest.services.IngresoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/ingresos")
public class IngresoController {

	private final IngresoService ingresoService;

	@PostMapping
	public ResponseEntity<Ingresos> registrarIngreso(@RequestBody IngresoRequestDto dto) {
		Ingresos ingreso = ingresoService.registrarIngresos(dto);
		return ResponseEntity.status(HttpStatus.CREATED).body(ingreso);
	}

	@GetMapping
	public ResponseEntity<List<Ingresos>> obtenerTodosLosIngresos() {
		List<Ingresos> ingresos = ingresoService.obtenerTodosLosIngresos();
		if (ingresos.isEmpty()) {
			ResponseEntity.status(HttpStatus.NO_CONTENT).body(null);
		}
		return ResponseEntity.ok(ingresos);
	}

	@GetMapping("/{id]")
	public ResponseEntity<Ingresos> obtenerIngresoPorId(@PathVariable Long id) {
		Ingresos ingreso = ingresoService.obtenerIngresoPorId(id);
		return ResponseEntity.ok(ingreso);
	}

	@PutMapping("/{id}")
	public ResponseEntity<Ingresos> editarIngreso(@PathVariable Long id, @RequestBody IngresoRequestDto dto) {
		Ingresos ingresoActualizado = ingresoService.editarIngreso(id, dto);
		return ResponseEntity.ok(ingresoActualizado);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> eliminarIngreso(@PathVariable Long id) {
		ingresoService.eliminarIngreso(id);
		return ResponseEntity.noContent().build();
	}

	@GetMapping("/filtrarPorFecha")
 	public ResponseEntity<List<Ingresos>> obtenerIngresosPorFecha(@RequestParam LocalDate fecha) {
		List<Ingresos> ingresos = ingresoService.filtrarPorFecha(fecha);
		return ResponseEntity.ok(ingresos);
	}

	@GetMapping("/filtrarPorRangoDeFechas")
	public ResponseEntity<List<Ingresos>> obtenerIngresosPorRangoDeFechas(@RequestParam LocalDate fechaInicio, @RequestParam LocalDate fechaFin) {
		List<Ingresos> ingresos = ingresoService.filtrarPorRangoFechas(fechaInicio, fechaFin);
		return ResponseEntity.ok(ingresos);
	}
 }
