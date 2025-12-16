package com.tracker.coinquest.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "presupuesto", uniqueConstraints = @UniqueConstraint(columnNames = {"usuario_id", "mes", "anio"}))
// UniqueConstrains, para que las columnas mencionadas no puedan tener duplicados

public class Presupuesto {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	
	private BigDecimal montoTotal;
	private int mes;
	private int anio;
	
	// Relación con usuarios
	@ManyToOne
	@JoinColumn(name = "usuario_id", nullable = false)
	private Usuario usuario;
	
	// Relación con límite por categoria
	@OneToMany(mappedBy = "presupuesto", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<LimitesPorCategoria> limitesPorCategoria;
}
