package com.tracker.coinquest.repositories;

import com.tracker.coinquest.entities.Ingresos;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IngresoRepository extends JpaRepository<Ingresos, Long> {}
