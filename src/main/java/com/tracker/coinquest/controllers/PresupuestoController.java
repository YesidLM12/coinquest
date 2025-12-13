package com.tracker.coinquest.controllers;

import com.tracker.coinquest.dto.PresupuestoRequestDTO;
import com.tracker.coinquest.entities.Presupuesto;
import com.tracker.coinquest.services.PresupuestoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/presupuesto")
public class PresupuestoController {
	// Inyección de dependencias
	private final PresupuestoService presupuestoService;
	
	@PostMapping
	public ResponseEntity<Presupuesto> crearPresupuesto(@RequestBody PresupuestoRequestDTO dto) {
		Presupuesto presupuesto = presupuestoService.crearPresupuesto(dto);
		return ResponseEntity.ok(presupuesto);
	}
}
