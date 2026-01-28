package org.example.hellospringboot;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "videojuegos")
public class Videojuego {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String nombre;

    private String desarrollador;

    @Column(name = "anio_lanzamiento")
    private Integer anioLanzamiento;

    private String genero;

    private String plataforma;
}

