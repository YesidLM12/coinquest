package com.tracker.coinquest.dto;

import com.tracker.coinquest.entities.Avatar;
import com.tracker.coinquest.utils.Moneda;

public record RegistroRequestDTO(
				String username,
				String email,
				Avatar avatar,
				String password,
				Moneda moneda
) {
}
