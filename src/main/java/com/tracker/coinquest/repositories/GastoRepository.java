package com.tracker.coinquest.repositories;

import com.tracker.coinquest.entities.Gastos;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface GastoRepository extends JpaRepository<Gastos,Long> {
	List<Gastos> findByFecha(LocalDate fecha);
}
