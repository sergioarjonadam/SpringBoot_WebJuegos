package org.example.hellospringboot;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

interface VideojuegoRepository extends JpaRepository<Videojuego, Integer> {

    // Busca juegos cuya columna plataforma contenga el texto indicado (PC, PlayStation, etc.)
    List<Videojuego> findByPlataformaContainingIgnoreCase(String plataforma);

    // Devuelve todos los valores distintos de la columna plataforma (pueden venir combinados)
    @Query("select distinct v.plataforma from Videojuego v where v.plataforma is not null order by v.plataforma")
    List<String> findAllPlataformas();
}

