package com.tracker.coinquest.dto;

import com.tracker.coinquest.entities.Usuario;

import java.math.BigDecimal;

public record IngresoRequestDto(
				BigDecimal monto,
				String descripcion,
				Usuario usuario
){}
