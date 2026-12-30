package com.utm.refugio_backend.repository;

import com.utm.refugio_backend.model.Rescate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositorio JPA para realizar operaciones CRUD sobre la tabla "rescates".
 */
@Repository
public interface RescateRepository extends JpaRepository<Rescate, Long> {
}
