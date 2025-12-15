package com.tracker.coinquest.dto;

import com.tracker.coinquest.entities.LimitesPorCategoria;

import java.math.BigDecimal;
import java.time.Year;
import java.util.List;

public record PresupuestoDTO(
				int mes,
				Year anio,
				BigDecimal montoTotal,
				List<LimitesPorCategoria>limitesPorCategoria
) {
}
