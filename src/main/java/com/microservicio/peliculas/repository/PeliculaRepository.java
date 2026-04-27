package com.microservicio.peliculas.repository;

import com.microservicio.peliculas.model.Pelicula;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PeliculaRepository extends JpaRepository<Pelicula, Long> {

    List<Pelicula> findByGenero(String genero);

    List<Pelicula> findByDirector(String director);

    List<Pelicula> findByTituloContainingIgnoreCase(String titulo);
}
