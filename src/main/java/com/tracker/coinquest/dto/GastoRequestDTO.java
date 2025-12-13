package com.tracker.coinquest.dto;

import com.tracker.coinquest.entities.Usuario;
import com.tracker.coinquest.utils.Categoria;

import java.math.BigDecimal;
import java.time.LocalDate;

public record GastoRequestDTO(
				BigDecimal monto,
				LocalDate fecha,
				Categoria categoria,
				String descripcion,
				Usuario usuario
) {}
