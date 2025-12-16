package com.tracker.coinquest.entities;

import com.tracker.coinquest.utils.Categoria;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "limites_por_categoria")
public class LimitesPorCategoria {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	@Enumerated(EnumType.STRING)
	private Categoria categoria;
	
	private BigDecimal montoConsumido;
	private BigDecimal limite;
	
	// Relación con presupuesto
	@ManyToOne
	@JoinColumn(name = "presupuesto_id", nullable = false)
	private Presupuesto presupuesto;
}
