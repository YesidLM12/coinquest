package com.tracker.coinquest.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "user_progress")
public class UserProgress {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private BigDecimal xp;
	private Long nivel;
	private Long energia;
	private BigDecimal MonedasVirtuales;


	// relación con usuario
	@OneToOne
	@JoinColumn(name = "user_id", nullable = false)
	private Usuario usuario;

}
