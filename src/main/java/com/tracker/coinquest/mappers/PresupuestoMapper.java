package com.tracker.coinquest.mappers;

import com.tracker.coinquest.dto.PresupuestoDTO;
import com.tracker.coinquest.entities.Presupuesto;
import org.springframework.stereotype.Component;

@Component
public class PresupuestoMapper {
	
	public static Presupuesto toEntity(PresupuestoDTO dto){
			return Presupuesto.builder()
							       .montoTotal(dto.montoTotal())
							       .limitesPorCategoria(dto.limitesPorCategoria())
							       .mes(dto.mes())
							       .anio(dto.anio())
							       .build();
	}
}
