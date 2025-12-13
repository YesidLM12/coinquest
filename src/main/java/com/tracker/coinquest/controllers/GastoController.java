package com.tracker.coinquest.controllers;

import com.tracker.coinquest.dto.GastoRequestDTO;
import com.tracker.coinquest.entities.Gastos;
import com.tracker.coinquest.services.GastoServices;
import com.tracker.coinquest.utils.Categoria;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/gastos")
public class GastoController {
	
	private final GastoServices gastoServices;
	
	/*
	* =============================================================================
	*                             OPERACIONES BÁSICAS
	* =============================================================================
	*/
	
	@PostMapping
	public ResponseEntity<Gastos> registrarGasto(@RequestBody GastoRequestDTO dto) {
		Gastos gasto = gastoServices.registrarGasto(dto);
		return ResponseEntity.status(HttpStatus.CREATED).body(gasto);
	}
	
	@GetMapping
	public ResponseEntity<List<Gastos>> obtenerTodosLosGastos() {
		List<Gastos> gastos = gastoServices.obtenerTodosLosGastos();
		if(gastos.isEmpty()){
				ResponseEntity.status(HttpStatus.NO_CONTENT).body(null);
		}
		return ResponseEntity.ok(gastos);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Gastos> obtenerGastoPorId(@PathVariable Long id) {
			Gastos gasto = gastoServices.obtenerGastoPorId(id);
			return ResponseEntity.ok(gasto);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Gastos> editarGasto(@PathVariable Long id, @RequestBody GastoRequestDTO dto) {
			Gastos gastoActualizado = gastoServices.editarGasto(id, dto);
			return ResponseEntity.ok(gastoActualizado);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> eliminarGasto(@PathVariable Long id) {
			gastoServices.eliminarGasto(id);
			return ResponseEntity.noContent().build();
	}
	
	
	/* =============================================================================
	*                        OPERACIONES ADICIONALES
	* =============================================================================
	*/
	
	@GetMapping("/filtrarPorFecha")
	public ResponseEntity<List<Gastos>> obtenerGastosPorFecha(@RequestParam LocalDate fecha) {
			List<Gastos> gastos = gastoServices.filtrarPorFecha(fecha);
			return ResponseEntity.ok(gastos);
	}
	
	@GetMapping("/filtrarPorCategoria")
	public ResponseEntity<List<Gastos>> obtenerGastosPorCategoria(@RequestParam Categoria categoria) {
			List<Gastos> gastos = gastoServices.filtrarGastosPorCategoria(categoria);
			return ResponseEntity.ok(gastos);
	}
	
	@GetMapping("/filtrarPorRangoDeFechas")
	public ResponseEntity<List<Gastos>> obtenerGastosPorRangoDeFechas(@RequestParam LocalDate fechaInicio, @RequestParam LocalDate fechaFin) {
			List<Gastos> gastos = gastoServices.filtrarPorRangoFechas(fechaInicio, fechaFin);
			return ResponseEntity.ok(gastos);
	}
	
	@GetMapping("/filtrarPorRangoDeFechasYCategoria")
	public ResponseEntity<List<Gastos>> obtenerGastosPorRangoDeFechasYCategoria(@RequestParam LocalDate fechaInicio, @RequestParam LocalDate fechaFin, @RequestParam Categoria categoria) {
			List<Gastos> gastos = gastoServices.filtrarGastosPorRangoFechasYCategoria(fechaInicio, fechaFin, categoria);
			return ResponseEntity.ok(gastos);
	}
}
