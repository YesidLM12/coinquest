package com.tracker.coinquest.entities;

import com.tracker.coinquest.utils.Categoria;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.Year;
import java.util.List;
import java.util.Map;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "presupuesto")
public class Presupuesto {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	
	private BigDecimal montoTotal;
	private int mes;
	private Year anio;
	
	// Relación con usuarios
	@OneToOne
	@JoinColumn(name = "usuario_id", nullable = false)
	private  Usuario usuario;
	
	// Realción con Limites por categoria
	@OneToMany(mappedBy = "presupuesto", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<LimitesPorCategoria> limitesPorCategoria;
	
}
