package com.tracker.coinquest.utils;

import com.tracker.coinquest.dto.GastoRequestDTO;
import com.tracker.coinquest.dto.LoginRequestDTO;
import com.tracker.coinquest.dto.PresupuestoRequestDTO;
import com.tracker.coinquest.dto.RegistroRequestDTO;

import java.time.LocalDate;
import java.time.Year;

public class Validaciones {
	
	public static void gastoDTOValido(GastoRequestDTO dto) {
		if (dto.monto() == null || dto.monto().doubleValue() <= 0) {
			throw new IllegalArgumentException("El monto del gasto debe ser mayor a cero.");
		}
		if (dto.fecha() == null || dto.fecha().isAfter(LocalDate.now())) {
			throw new IllegalArgumentException("La fecha del gasto no puede ser nula.");
		}
		if (dto.categoria() == null) {
			throw new IllegalArgumentException("La categoría del gasto no puede ser nula.");
		}
		if (dto.descripcion() == null || dto.descripcion().isBlank()) {
			throw new IllegalArgumentException("La descripción del gasto no puede estar vacía.");
		}
	}
	
	public static void registroDTOValido(RegistroRequestDTO dto) {
		if (dto.username() == null || dto.username().isBlank()) {
			throw new IllegalArgumentException("El nombre no puede estar vacío.");
		}
		if (dto.email() == null || dto.email().isBlank() || !dto.email().contains("@")) {
			throw new IllegalArgumentException("El email no es válido.");
		}
		if (dto.password() == null || dto.password().length() < 6) {
			throw new IllegalArgumentException("La contraseña debe tener al menos 6 caracteres.");
		}
	}
	
	public static void loginDTOValido(LoginRequestDTO dto) {
		if (dto.email() == null || dto.email().isBlank() || !dto.email().contains("@")) {
			throw new IllegalArgumentException("El email no es válido.");
		}
		if (dto.password() == null || dto.password().isBlank()) {
			throw new IllegalArgumentException("La contraseña no puede estar vacía.");
		}
	}
	
	public static void passwordValida(String password) {
		if (password == null || password.length() < 6) {
			throw new IllegalArgumentException("La contraseña debe tener al menos 6 caracteres.");
		}
	}
	
	public static void presupuestoDTOValido(PresupuestoRequestDTO dto) {
			
			if (dto.montoTotal() == null || dto.montoTotal().doubleValue() <= 0) {
					throw new IllegalArgumentException("El monto total debe ser mayor a cero.");
			}
			
			if (dto.mes() < 1 || dto.mes() > 12) {
					throw new IllegalArgumentException("El mes debe estar entre 1 y 12.");
			}
			
			if (dto.anio() == null || dto.anio().getValue() < Year.now().getValue()) {
					throw new IllegalArgumentException("El año debe ser mayor o igual al año actual.");
			}
	}
	
}
