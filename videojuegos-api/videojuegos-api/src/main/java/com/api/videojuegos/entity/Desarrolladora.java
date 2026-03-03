package com.api.videojuegos.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "desarrolladoras")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Desarrolladora {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre de la desarrolladora es obligatorio")
    @Column(nullable = false, unique = true)
    private String nombre;

    @Column(name = "sitio_web")
    private String sitioWeb;

    @OneToMany(mappedBy = "desarrolladora", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnore
    private List<Videojuego> videojuegos = new ArrayList<>();
}
