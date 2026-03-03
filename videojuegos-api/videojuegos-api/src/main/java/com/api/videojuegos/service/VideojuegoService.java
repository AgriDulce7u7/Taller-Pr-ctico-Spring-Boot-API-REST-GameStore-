package com.api.videojuegos.service;

import com.api.videojuegos.entity.Desarrolladora;
import com.api.videojuegos.entity.Genero;
import com.api.videojuegos.entity.Videojuego;
import com.api.videojuegos.exception.ResourceNotFoundException;
import com.api.videojuegos.repository.DesarrolladoraRepository;
import com.api.videojuegos.repository.VideojuegoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VideojuegoService {

    private static final double IVA = 1.19;

    @Autowired
    private VideojuegoRepository videojuegoRepository;

    @Autowired
    private DesarrolladoraRepository desarrolladoraRepository;

    // =========================================================
    // Método auxiliar: calcular y asignar precioConIva
    // =========================================================
    private Videojuego calcularPrecioConIva(Videojuego v) {
        v.setPrecioConIva(Math.round(v.getPrecio() * IVA * 100.0) / 100.0);
        return v;
    }

    private List<Videojuego> calcularPrecioConIvaLista(List<Videojuego> lista) {
        lista.forEach(this::calcularPrecioConIva);
        return lista;
    }

    // =========================================================
    // CRUD
    // =========================================================

    public List<Videojuego> listarTodos() {
        return calcularPrecioConIvaLista(videojuegoRepository.findAll());
    }

    public Videojuego obtenerPorId(Long id) {
        Videojuego v = videojuegoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Videojuego", id));
        return calcularPrecioConIva(v);
    }

    public Videojuego crear(Videojuego videojuego) {
        validar(videojuego);
        verificarDesarrolladora(videojuego);
        Videojuego guardado = videojuegoRepository.save(videojuego);
        return calcularPrecioConIva(guardado);
    }

    public Videojuego actualizar(Long id, Videojuego datosNuevos) {
        Videojuego existente = videojuegoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Videojuego", id));

        validar(datosNuevos);
        verificarDesarrolladora(datosNuevos);

        existente.setTitulo(datosNuevos.getTitulo());
        existente.setPrecio(datosNuevos.getPrecio());
        existente.setCodigoRegistro(datosNuevos.getCodigoRegistro());
        existente.setGenero(datosNuevos.getGenero());
        existente.setDesarrolladora(datosNuevos.getDesarrolladora());

        Videojuego actualizado = videojuegoRepository.save(existente);
        return calcularPrecioConIva(actualizado);
    }

    public void eliminar(Long id) {
        if (!videojuegoRepository.existsById(id)) {
            throw new ResourceNotFoundException("Videojuego", id);
        }
        videojuegoRepository.deleteById(id);
    }

    // =========================================================
    // Búsquedas
    // =========================================================

    public List<Videojuego> buscarPorTitulo(String titulo) {
        return calcularPrecioConIvaLista(
                videojuegoRepository.findByTituloContainingIgnoreCase(titulo)
        );
    }

    public List<Videojuego> buscarPorGenero(String generoStr) {
        try {
            Genero genero = Genero.valueOf(generoStr.toUpperCase());
            return calcularPrecioConIvaLista(videojuegoRepository.findByGenero(genero));
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(
                    "Género inválido: " + generoStr + ". Valores permitidos: ACCION, ESTRATEGIA, RPG, DEPORTES, OTROS"
            );
        }
    }

    public List<Videojuego> buscarPorRangoPrecio(Double precioMin, Double precioMax) {
        if (precioMin < 0 || precioMax < 0) {
            throw new IllegalArgumentException("Los precios del rango no pueden ser negativos");
        }
        if (precioMin > precioMax) {
            throw new IllegalArgumentException("El precio mínimo no puede ser mayor que el precio máximo");
        }
        return calcularPrecioConIvaLista(
                videojuegoRepository.findByRangoDePrecio(precioMin, precioMax)
        );
    }

    public List<Videojuego> obtenerUltimos5() {
        return calcularPrecioConIvaLista(videojuegoRepository.findUltimos5Registrados());
    }

    // =========================================================
    // Regla de Negocio: Aplicar Descuento
    // =========================================================

    public Videojuego aplicarDescuento(Long id, Double porcentaje) {
        if (porcentaje == null || porcentaje <= 0 || porcentaje >= 100) {
            throw new IllegalArgumentException(
                    "El porcentaje de descuento debe ser un valor entre 0 y 100 (exclusivo)"
            );
        }

        Videojuego videojuego = videojuegoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Videojuego", id));

        double factor = 1 - (porcentaje / 100.0);
        double nuevoPrecio = Math.round(videojuego.getPrecio() * factor * 100.0) / 100.0;
        videojuego.setPrecio(nuevoPrecio);

        Videojuego actualizado = videojuegoRepository.save(videojuego);
        return calcularPrecioConIva(actualizado);
    }

    // =========================================================
    // Validaciones privadas
    // =========================================================

    private void validar(Videojuego v) {
        if (v.getTitulo() == null || v.getTitulo().isBlank()) {
            throw new IllegalArgumentException("El título del videojuego no puede estar vacío");
        }
        if (v.getPrecio() == null) {
            throw new IllegalArgumentException("El precio es obligatorio");
        }
        if (v.getPrecio() < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo. Precio recibido: " + v.getPrecio());
        }
    }

    private void verificarDesarrolladora(Videojuego v) {
        if (v.getDesarrolladora() != null && v.getDesarrolladora().getId() != null) {
            Desarrolladora desarrolladora = desarrolladoraRepository
                    .findById(v.getDesarrolladora().getId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Desarrolladora", v.getDesarrolladora().getId()
                    ));
            v.setDesarrolladora(desarrolladora);
        }
    }
}
