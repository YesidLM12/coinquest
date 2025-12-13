package com.tracker.coinquest.repositories;

import com.tracker.coinquest.entities.Presupuesto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PresupuestoRepository extends JpaRepository<Presupuesto, Long> {
}
