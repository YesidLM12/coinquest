package com.tracker.coinquest.mappers;

import com.tracker.coinquest.dto.IngresoRequestDto;
import com.tracker.coinquest.entities.Ingresos;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class IngresoMapper {

	public static Ingresos toEntity(IngresoRequestDto dto) {
		 return  Ingresos.builder()
						         .monto(dto.monto())
						         .fecha(LocalDate.now())
						         .usuario(dto.usuario())
						         .build();
	}
}
