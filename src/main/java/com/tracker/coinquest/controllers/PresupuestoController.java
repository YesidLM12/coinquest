package com.tracker.coinquest.controllers;

import com.tracker.coinquest.dto.LoginResponseDTO;
import com.tracker.coinquest.dto.PresupuestoDTO;
import com.tracker.coinquest.entities.Presupuesto;
import com.tracker.coinquest.services.PresupuestoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/presupuesto")
public class PresupuestoController {
	// Inyección de dependencias
	private final PresupuestoService presupuestoService;
	
	@PostMapping
	public ResponseEntity<PresupuestoDTO> crearPresupuesto(@RequestBody PresupuestoDTO dto) {
		Presupuesto presupuesto = presupuestoService.crearPresupuesto(dto);
		return ResponseEntity.ok().build();
	}
	
	@GetMapping
	public ResponseEntity<List<Presupuesto>> obtenerPresupuesto (){
		List<Presupuesto> presupuesto = presupuestoService.getPresupuesto();
		return ResponseEntity.ok(presupuesto);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Presupuesto> editarPresupuesto (@PathVariable Long id, @RequestBody PresupuestoDTO dto){
		Presupuesto presupuesto = presupuestoService.editarPresupuesto(dto, id);
		return ResponseEntity.ok(presupuesto);
	}
}
