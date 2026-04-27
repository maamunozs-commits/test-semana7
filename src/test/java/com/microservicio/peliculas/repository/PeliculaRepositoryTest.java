package com.microservicio.peliculas.repository;

import com.microservicio.peliculas.model.Pelicula;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@DisplayName("Pruebas unitarias - PeliculaRepository")
class PeliculaRepositoryTest {

    @Autowired
    private PeliculaRepository peliculaRepository;

    @BeforeEach
    void setUp() {
        peliculaRepository.save(Pelicula.builder()
                .titulo("Inception")
                .director("Christopher Nolan")
                .genero("Ciencia Ficción")
                .anioEstreno(2010)
                .duracionMinutos(148)
                .sinopsis("Un ladrón que roba secretos en los sueños.")
                .build());

        peliculaRepository.save(Pelicula.builder()
                .titulo("Matrix")
                .director("Las Hermanas Wachowski")
                .genero("Ciencia Ficción")
                .anioEstreno(1999)
                .duracionMinutos(136)
                .sinopsis("Un hacker descubre que el mundo es una simulación.")
                .build());

        peliculaRepository.save(Pelicula.builder()
                .titulo("El Padrino")
                .director("Francis Ford Coppola")
                .genero("Drama")
                .anioEstreno(1972)
                .duracionMinutos(175)
                .sinopsis("La historia de la familia Corleone.")
                .build());
    }

    @AfterEach
    void tearDown() {
        peliculaRepository.deleteAll();
    }

    // ===================== TEST 1 =====================
    @Test
    @DisplayName("Debe guardar y encontrar película por ID")
    void debeGuardarYEncontrarPeliculaPorId() {
        // Arrange
        Pelicula pelicula = Pelicula.builder()
                .titulo("Forrest Gump")
                .director("Robert Zemeckis")
                .genero("Drama")
                .anioEstreno(1994)
                .duracionMinutos(142)
                .sinopsis("La historia de un hombre simple.")
                .build();

        // Act
        Pelicula guardada = peliculaRepository.save(pelicula);
        Optional<Pelicula> encontrada = peliculaRepository.findById(guardada.getId());

        // Assert
        assertThat(encontrada).isPresent();
        assertThat(encontrada.get().getTitulo()).isEqualTo("Forrest Gump");
    }

    // ===================== TEST 2 =====================
    @Test
    @DisplayName("Debe buscar películas por género")
    void debeBuscarPeliculasPorGenero() {
        // Act
        List<Pelicula> peliculas = peliculaRepository.findByGenero("Ciencia Ficción");

        // Assert
        assertThat(peliculas).isNotNull();
        assertThat(peliculas).hasSize(2);
        assertThat(peliculas).extracting(Pelicula::getGenero)
                .containsOnly("Ciencia Ficción");
    }

    // ===================== TEST 3 =====================
    @Test
    @DisplayName("Debe buscar película por título (ignorando mayúsculas)")
    void debeBuscarPeliculaPorTituloIgnorandoMayusculas() {
        // Act
        List<Pelicula> peliculas = peliculaRepository.findByTituloContainingIgnoreCase("inception");

        // Assert
        assertThat(peliculas).hasSize(1);
        assertThat(peliculas.get(0).getTitulo()).isEqualTo("Inception");
    }

    // ===================== TEST 4 =====================
    @Test
    @DisplayName("Debe retornar lista vacía cuando el género no existe")
    void debeRetornarListaVaciaCuandoGeneroNoExiste() {
        // Act
        List<Pelicula> peliculas = peliculaRepository.findByGenero("Animación");

        // Assert
        assertThat(peliculas).isEmpty();
    }
}
