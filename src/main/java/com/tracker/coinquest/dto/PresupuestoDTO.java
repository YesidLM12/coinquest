package com.tracker.coinquest.dto;

import com.tracker.coinquest.entities.LimitesPorCategoria;
import com.tracker.coinquest.entities.Presupuesto;

import java.math.BigDecimal;
import java.time.Year;
import java.util.List;

public record PresupuestoDTO(
				int mes,
				int anio,
				BigDecimal montoTotal,
				List<LimitesPorCategoria>limitesPorCategoria
) {
}
