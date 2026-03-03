package com.api.videojuegos.controller;

import com.api.videojuegos.entity.Videojuego;
import com.api.videojuegos.service.VideojuegoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/videojuegos")
public class VideojuegoController {

    @Autowired
    private VideojuegoService videojuegoService;

    /**
     * GET /api/videojuegos
     * Listar todos los videojuegos
     */
    @GetMapping
    public ResponseEntity<List<Videojuego>> listarTodos() {
        return ResponseEntity.ok(videojuegoService.listarTodos());
    }

    /**
     * GET /api/videojuegos/{id}
     * Obtener videojuego por ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<Videojuego> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(videojuegoService.obtenerPorId(id));
    }

    /**
     * POST /api/videojuegos
     * Crear un nuevo videojuego
     */
    @PostMapping
    public ResponseEntity<Videojuego> crear(@Valid @RequestBody Videojuego videojuego) {
        Videojuego creado = videojuegoService.crear(videojuego);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    /**
     * PUT /api/videojuegos/{id}
     * Actualizar un videojuego por completo
     */
    @PutMapping("/{id}")
    public ResponseEntity<Videojuego> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody Videojuego videojuego) {
        return ResponseEntity.ok(videojuegoService.actualizar(id, videojuego));
    }

    /**
     * DELETE /api/videojuegos/{id}
     * Eliminar un videojuego
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> eliminar(@PathVariable Long id) {
        videojuegoService.eliminar(id);
        return ResponseEntity.ok(Map.of(
                "mensaje", "Videojuego con ID " + id + " eliminado exitosamente"
        ));
    }

    /**
     * GET /api/videojuegos/buscar?titulo={texto}
     * Búsqueda por título
     */
    @GetMapping("/buscar")
    public ResponseEntity<List<Videojuego>> buscarPorTitulo(
            @RequestParam String titulo) {
        return ResponseEntity.ok(videojuegoService.buscarPorTitulo(titulo));
    }

    /**
     * GET /api/videojuegos/genero?genero={genero}
     * Búsqueda por género
     */
    @GetMapping("/genero")
    public ResponseEntity<List<Videojuego>> buscarPorGenero(
            @RequestParam String genero) {
        return ResponseEntity.ok(videojuegoService.buscarPorGenero(genero));
    }

    /**
     * GET /api/videojuegos/rango-precio?min={min}&max={max}
     * Búsqueda por rango de precio
     */
    @GetMapping("/rango-precio")
    public ResponseEntity<List<Videojuego>> buscarPorRangoPrecio(
            @RequestParam Double min,
            @RequestParam Double max) {
        return ResponseEntity.ok(videojuegoService.buscarPorRangoPrecio(min, max));
    }

    /**
     * GET /api/videojuegos/ultimos
     * Últimos 5 videojuegos registrados
     */
    @GetMapping("/ultimos")
    public ResponseEntity<List<Videojuego>> obtenerUltimos() {
        return ResponseEntity.ok(videojuegoService.obtenerUltimos5());
    }

    /**
     * PATCH /api/videojuegos/{id}/descuento?porcentaje={valor}
     * Aplicar descuento a un videojuego específico
     */
    @PatchMapping("/{id}/descuento")
    public ResponseEntity<Videojuego> aplicarDescuento(
            @PathVariable Long id,
            @RequestParam Double porcentaje) {
        return ResponseEntity.ok(videojuegoService.aplicarDescuento(id, porcentaje));
    }
}
