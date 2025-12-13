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
	
	// relación con presupuesto
	@OneToOne(mappedBy = "usuario", cascade = CascadeType.ALL, orphanRemoval = true)
	private Presupuesto presupuesto;
	
	// relación con avatar
	@OneToOne(mappedBy = "usuario", cascade = CascadeType.ALL, orphanRemoval = true)
	private Avatar avatar;
	
	public void addGasto(Gastos gasto) {
			gastos.add(gasto);
			gasto.setUsuario(this);
	}
	
	public void removeGasto(Gastos gasto) {
			gastos.remove(gasto);
			gasto.setUsuario(null);
	}
	
	public void asignarPresupuesto(Presupuesto presupuesto) {
			this.presupuesto = presupuesto;
			presupuesto.setUsuario(this);
	}
	
	public void eliminarPresupuesto(Presupuesto presupuesto) {
			this.presupuesto = null;
			presupuesto.setUsuario(null);
	}
	
	public void asignarAvatar(Avatar avatar){
			this.avatar = avatar;
			avatar.setUsuario(this);
	}
	
	public void eliminarAvatar(Avatar avatar){
			this.avatar = null;
			avatar.setUsuario(null);
	}
}
