package com.tracker.coinquest.services;

import com.tracker.coinquest.dto.PresupuestoRequestDTO;
import com.tracker.coinquest.entities.Presupuesto;
import com.tracker.coinquest.mappers.PresupuestoMapper;
import com.tracker.coinquest.repositories.PresupuestoRepository;
import com.tracker.coinquest.utils.Validaciones;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PresupuestoService {

	private final PresupuestoRepository presupuestoRepository;
	
	public Presupuesto crearPresupuesto (PresupuestoRequestDTO dto){
			Validaciones.presupuestoDTOValido(dto);
			Presupuesto presupuesto = PresupuestoMapper.toEntity(dto);
			return presupuestoRepository.save(presupuesto);
	}
	
	public Presupuesto editarPresupuesto(PresupuestoRequestDTO dto, Long id){
			Validaciones.presupuestoDTOValido(dto);
			
			Presupuesto presupuestoExistente = presupuestoRepository.findById(id)
         .orElseThrow(() -> new IllegalArgumentException("Presupuesto no encontrado con ID: " + id));
			
			presupuestoExistente.setMes(dto.mes());
			presupuestoExistente.setAnio(dto.anio());
			presupuestoExistente.setMontoTotal(dto.montoTotal());
			presupuestoExistente.setLimitesPorCategoria(dto.limitesPorCategoria());
			
			return presupuestoRepository.save(presupuestoExistente);
	}
	
	// todo ==> implementar validar limites y generar alertas
}
