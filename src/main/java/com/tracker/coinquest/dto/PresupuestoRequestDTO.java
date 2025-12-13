package com.tracker.coinquest.dto;

import com.tracker.coinquest.entities.LimitesPorCategoria;
import com.tracker.coinquest.utils.Categoria;

import java.math.BigDecimal;
import java.time.Year;
import java.util.List;
import java.util.Map;

public record PresupuestoRequestDTO(
				int mes,
				Year anio,
				BigDecimal montoTotal,
				List<LimitesPorCategoria>limitesPorCategoria
) {
}
