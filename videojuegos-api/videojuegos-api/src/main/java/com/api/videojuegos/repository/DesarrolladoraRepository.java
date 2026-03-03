package com.api.videojuegos.repository;

import com.api.videojuegos.entity.Desarrolladora;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface DesarrolladoraRepository extends JpaRepository<Desarrolladora, Long> {

    Optional<Desarrolladora> findByNombre(String nombre);

    boolean existsByNombre(String nombre);
}
