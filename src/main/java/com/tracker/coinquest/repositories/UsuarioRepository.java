package com.tracker.coinquest.repositories;

import com.tracker.coinquest.entities.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario,Long> {
Usuario findByEmail(String email);
}
