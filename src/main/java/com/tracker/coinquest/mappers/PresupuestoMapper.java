package com.tracker.coinquest.mappers;

import com.tracker.coinquest.dto.PresupuestoRequestDTO;
import com.tracker.coinquest.entities.Presupuesto;
import org.springframework.stereotype.Component;

@Component
public class PresupuestoMapper {
	
	public static Presupuesto toEntity(PresupuestoRequestDTO dto){
			return Presupuesto.builder()
							       .montoTotal(dto.montoTotal())
							       .limitesPorCategoria(dto.limitesPorCategoria())
							       .mes(dto.mes())
							       .anio(dto.anio())
							       .build();
	}
}
