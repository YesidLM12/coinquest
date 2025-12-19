package com.tracker.coinquest.utils;

import com.tracker.coinquest.dto.*;
import com.tracker.coinquest.exceptions.ValidationException;

import java.time.LocalDate;
import java.time.Year;

public class Validaciones {
	
	public static void gastoDTOValido(GastoRequestDTO dto) {
		if (dto.monto() == null || dto.monto().doubleValue() <= 0) {
			throw new ValidationException("El monto del gasto debe ser mayor a cero.");
		}
		if (dto.fecha() == null || dto.fecha().isAfter(LocalDate.now())) {
			throw new ValidationException("La fecha del gasto no puede ser nula.");
		}
		if (dto.categoria() == null) {
			throw new ValidationException("La categoría del gasto no puede ser nula.");
		}
		if (dto.descripcion() == null || dto.descripcion().isBlank()) {
			throw new ValidationException("La descripción del gasto no puede estar vacía.");
		}
	}

	public static void ingresoDtoValido(IngresoRequestDto dto) {
		if (dto.monto() == null || dto.monto().doubleValue() <= 0) {
			throw new ValidationException("El monto del ingreso debe ser mayor a cero.");
		}

		if (dto.descripcion() == null || dto.descripcion().isBlank()) {
			throw new ValidationException("La descripción del ingreso no puede estar vacía.");
		}

		if (dto.usuario() == null) {
			throw new ValidationException("El usuario del ingreso no puede ser nulo.");
		}
	}

	
	public static void passwordValida(String password) {
		if (password == null || password.length() < 6) {
			throw new ValidationException("La contraseña debe tener al menos 6 caracteres.");
		}
	}
}
