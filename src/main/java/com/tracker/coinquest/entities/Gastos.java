package com.tracker.coinquest.entities;

import com.tracker.coinquest.utils.Categoria;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "gastos")
public class Gastos {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private BigDecimal monto;
	private LocalDate fecha;
	
	@Enumerated(EnumType.STRING)
	private Categoria categoria;
	
	private String descripcion;
	
	// Relación con usuario
	@ManyToOne
	@JoinColumn(name = "usuario_id", nullable = false)
	private Usuario usuario;
}
