package com.tracker.coinquest.entities;

import com.tracker.coinquest.utils.Moneda;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "usuarios")
public class Usuario {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private String username;
	private String email;
	private String password;
	
	@Enumerated(EnumType.STRING)
	private Moneda moneda;
	
	private LocalDate fecha_registro;
	
	// relación con gastos
	@OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<Gastos> gastos = new ArrayList<>();

	// Relación con ingresos
	@OneToMany(mappedBy = "usuario", cascade =  CascadeType.ALL, orphanRemoval = true)
	private List<Ingresos> ingresos = new ArrayList<>();
	
	// relación con presupuesto
	@OneToOne(mappedBy = "usuario", cascade = CascadeType.ALL, orphanRemoval = true)
	private Presupuesto presupuesto;
	
	// relación con avatar
	@OneToOne
	(mappedBy = "usuario", cascade = CascadeType.ALL, orphanRemoval = true)
	private Avatar avatar;

	// relación con userProgress
	@OneToOne(mappedBy = "usuario", cascade = CascadeType.ALL, orphanRemoval = true)
	private UserProgress userProgress;
}
