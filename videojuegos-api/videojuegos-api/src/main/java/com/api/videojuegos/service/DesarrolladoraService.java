package com.api.videojuegos.service;

import com.api.videojuegos.entity.Desarrolladora;
import com.api.videojuegos.exception.ResourceNotFoundException;
import com.api.videojuegos.repository.DesarrolladoraRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DesarrolladoraService {

    @Autowired
    private DesarrolladoraRepository desarrolladoraRepository;

    /**
     * Obtiene todas las desarrolladoras
     */
    public List<Desarrolladora> listarTodas() {
        return desarrolladoraRepository.findAll();
    }

    /**
     * Obtiene una desarrolladora por ID
     */
    public Desarrolladora obtenerPorId(Long id) {
        return desarrolladoraRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Desarrolladora", id));
    }

    /**
     * Crea una nueva desarrolladora con validaciones
     */
    public Desarrolladora crear(Desarrolladora desarrolladora) {
        if (desarrolladora.getNombre() == null || desarrolladora.getNombre().isBlank()) {
            throw new IllegalArgumentException("El nombre de la desarrolladora no puede estar vacío");
        }

        if (desarrolladoraRepository.existsByNombre(desarrolladora.getNombre())) {
            throw new IllegalArgumentException(
                    "Ya existe una desarrolladora con el nombre: " + desarrolladora.getNombre()
            );
        }

        return desarrolladoraRepository.save(desarrolladora);
    }
}
