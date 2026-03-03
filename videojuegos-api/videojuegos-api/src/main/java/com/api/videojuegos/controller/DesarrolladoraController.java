package com.api.videojuegos.controller;

import com.api.videojuegos.entity.Desarrolladora;
import com.api.videojuegos.service.DesarrolladoraService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/desarrolladoras")
public class DesarrolladoraController {

    @Autowired
    private DesarrolladoraService desarrolladoraService;

    /**
     * GET /api/desarrolladoras
     * Listar todas las desarrolladoras
     */
    @GetMapping
    public ResponseEntity<List<Desarrolladora>> listarTodas() {
        return ResponseEntity.ok(desarrolladoraService.listarTodas());
    }

    /**
     * GET /api/desarrolladoras/{id}
     * Obtener desarrolladora por ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<Desarrolladora> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(desarrolladoraService.obtenerPorId(id));
    }

    /**
     * POST /api/desarrolladoras
     * Crear nueva desarrolladora
     */
    @PostMapping
    public ResponseEntity<Desarrolladora> crear(@Valid @RequestBody Desarrolladora desarrolladora) {
        Desarrolladora creada = desarrolladoraService.crear(desarrolladora);
        return ResponseEntity.status(HttpStatus.CREATED).body(creada);
    }
}
