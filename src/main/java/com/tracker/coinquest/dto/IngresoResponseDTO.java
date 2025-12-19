package com.tracker.coinquest.dto;

import java.math.BigDecimal;

public record IngresoResponseDTO(
				Long id,
				BigDecimal monto,
				String descripcion,
				Long usuarioId
) {}
