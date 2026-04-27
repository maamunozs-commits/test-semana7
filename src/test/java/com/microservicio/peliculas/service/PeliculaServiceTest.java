package com.microservicio.peliculas.service;

import com.microservicio.peliculas.model.Pelicula;
import com.microservicio.peliculas.repository.PeliculaRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("Pruebas unitarias - PeliculaService")
class PeliculaServiceTest {

    @Mock
    private PeliculaRepository peliculaRepository;

    @InjectMocks
    private PeliculaService peliculaService;

    private Pelicula peliculaMock;

    @BeforeEach
    void setUp() {
        peliculaMock = Pelicula.builder()
                .id(1L)
                .titulo("Inception")
                .director("Christopher Nolan")
                .genero("Ciencia Ficción")
                .anioEstreno(2010)
                .duracionMinutos(148)
                .sinopsis("Un ladrón que roba secretos a través de los sueños.")
                .build();
    }

    @AfterEach
    void tearDown() {
        peliculaMock = null;
    }

    // ===================== TEST 1 =====================
    @Test
    @DisplayName("Debe retornar todas las películas")
    void debeRetornarTodasLasPeliculas() {
        // Arrange
        Pelicula pelicula2 = Pelicula.builder()
                .id(2L)
                .titulo("Matrix")
                .director("Las Hermanas Wachowski")
                .genero("Ciencia Ficción")
                .anioEstreno(1999)
                .duracionMinutos(136)
                .sinopsis("Un hacker descubre que el mundo es una simulación.")
                .build();

        when(peliculaRepository.findAll()).thenReturn(Arrays.asList(peliculaMock, pelicula2));

        // Act
        List<Pelicula> resultado = peliculaService.obtenerTodas();

        // Assert
        assertThat(resultado).isNotNull();
        assertThat(resultado).hasSize(2);
        assertThat(resultado.get(0).getTitulo()).isEqualTo("Inception");
        assertThat(resultado.get(1).getTitulo()).isEqualTo("Matrix");
        verify(peliculaRepository, times(1)).findAll();
    }

    // ===================== TEST 2 =====================
    @Test
    @DisplayName("Debe retornar una película por ID existente")
    void debeRetornarPeliculaPorIdExistente() {
        // Arrange
        when(peliculaRepository.findById(1L)).thenReturn(Optional.of(peliculaMock));

        // Act
        Optional<Pelicula> resultado = peliculaService.obtenerPorId(1L);

        // Assert
        assertThat(resultado).isPresent();
        assertThat(resultado.get().getTitulo()).isEqualTo("Inception");
        assertThat(resultado.get().getDirector()).isEqualTo("Christopher Nolan");
        verify(peliculaRepository, times(1)).findById(1L);
    }

    // ===================== TEST 3 =====================
    @Test
    @DisplayName("Debe retornar vacío cuando el ID no existe")
    void debeRetornarVacioCuandoIdNoExiste() {
        // Arrange
        when(peliculaRepository.findById(anyLong())).thenReturn(Optional.empty());

        // Act
        Optional<Pelicula> resultado = peliculaService.obtenerPorId(99L);

        // Assert
        assertThat(resultado).isEmpty();
        verify(peliculaRepository, times(1)).findById(99L);
    }

    // ===================== TEST 4 =====================
    @Test
    @DisplayName("Debe guardar una nueva película correctamente")
    void debeGuardarPeliculaCorrectamente() {
        // Arrange
        Pelicula nuevaPelicula = Pelicula.builder()
                .titulo("El Padrino")
                .director("Francis Ford Coppola")
                .genero("Drama")
                .anioEstreno(1972)
                .duracionMinutos(175)
                .sinopsis("La historia de la familia Corleone.")
                .build();

        Pelicula peliculaGuardada = Pelicula.builder()
                .id(3L)
                .titulo("El Padrino")
                .director("Francis Ford Coppola")
                .genero("Drama")
                .anioEstreno(1972)
                .duracionMinutos(175)
                .sinopsis("La historia de la familia Corleone.")
                .build();

        when(peliculaRepository.save(any(Pelicula.class))).thenReturn(peliculaGuardada);

        // Act
        Pelicula resultado = peliculaService.guardar(nuevaPelicula);

        // Assert
        assertThat(resultado).isNotNull();
        assertThat(resultado.getId()).isEqualTo(3L);
        assertThat(resultado.getTitulo()).isEqualTo("El Padrino");
        verify(peliculaRepository, times(1)).save(any(Pelicula.class));
    }

    // ===================== TEST 5 =====================
    @Test
    @DisplayName("Debe eliminar película existente y retornar true")
    void debeEliminarPeliculaExistenteYRetornarTrue() {
        // Arrange
        when(peliculaRepository.existsById(1L)).thenReturn(true);
        doNothing().when(peliculaRepository).deleteById(1L);

        // Act
        boolean resultado = peliculaService.eliminar(1L);

        // Assert
        assertThat(resultado).isTrue();
        verify(peliculaRepository, times(1)).existsById(1L);
        verify(peliculaRepository, times(1)).deleteById(1L);
    }

    // ===================== TEST 6 =====================
    @Test
    @DisplayName("Debe retornar false al eliminar película que no existe")
    void debeRetornarFalseAlEliminarPeliculaNoExistente() {
        // Arrange
        when(peliculaRepository.existsById(99L)).thenReturn(false);

        // Act
        boolean resultado = peliculaService.eliminar(99L);

        // Assert
        assertThat(resultado).isFalse();
        verify(peliculaRepository, times(1)).existsById(99L);
        verify(peliculaRepository, never()).deleteById(anyLong());
    }

    // ===================== TEST 7 =====================
    @Test
    @DisplayName("Debe actualizar una película existente")
    void debeActualizarPeliculaExistente() {
        // Arrange
        Pelicula datosActualizados = Pelicula.builder()
                .titulo("Inception - Edición Especial")
                .director("Christopher Nolan")
                .genero("Ciencia Ficción")
                .anioEstreno(2010)
                .duracionMinutos(160)
                .sinopsis("Versión extendida.")
                .build();

        Pelicula peliculaActualizada = Pelicula.builder()
                .id(1L)
                .titulo("Inception - Edición Especial")
                .director("Christopher Nolan")
                .genero("Ciencia Ficción")
                .anioEstreno(2010)
                .duracionMinutos(160)
                .sinopsis("Versión extendida.")
                .build();

        when(peliculaRepository.findById(1L)).thenReturn(Optional.of(peliculaMock));
        when(peliculaRepository.save(any(Pelicula.class))).thenReturn(peliculaActualizada);

        // Act
        Optional<Pelicula> resultado = peliculaService.actualizar(1L, datosActualizados);

        // Assert
        assertThat(resultado).isPresent();
        assertThat(resultado.get().getTitulo()).isEqualTo("Inception - Edición Especial");
        assertThat(resultado.get().getDuracionMinutos()).isEqualTo(160);
        verify(peliculaRepository, times(1)).findById(1L);
        verify(peliculaRepository, times(1)).save(any(Pelicula.class));
    }
}
