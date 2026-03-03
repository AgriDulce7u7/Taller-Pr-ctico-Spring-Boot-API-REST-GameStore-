package com.api.videojuegos.repository;

import com.api.videojuegos.entity.Genero;
import com.api.videojuegos.entity.Videojuego;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VideojuegoRepository extends JpaRepository<Videojuego, Long> {

    // Derived Query: Buscar por género específico
    List<Videojuego> findByGenero(Genero genero);

    // Derived Query: Buscar por título conteniendo palabra (case insensitive)
    List<Videojuego> findByTituloContainingIgnoreCase(String titulo);

    // JPQL: Buscar videojuegos en rango de precios
    @Query("SELECT v FROM Videojuego v WHERE v.precio >= :precioMin AND v.precio <= :precioMax")
    List<Videojuego> findByRangoDePrecio(@Param("precioMin") Double precioMin,
                                         @Param("precioMax") Double precioMax);

    // Consulta Nativa: Últimos 5 videojuegos registrados ordenados por fechaCreacion DESC
    @Query(value = "SELECT * FROM videojuegos ORDER BY fecha_creacion DESC LIMIT 5",
            nativeQuery = true)
    List<Videojuego> findUltimos5Registrados();
}
