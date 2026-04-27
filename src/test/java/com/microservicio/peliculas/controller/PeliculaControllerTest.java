package com.microservicio.peliculas.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.microservicio.peliculas.model.Pelicula;
import com.microservicio.peliculas.service.PeliculaService;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(PeliculaController.class)
@DisplayName("Pruebas unitarias - PeliculaController")
class PeliculaControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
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
    @DisplayName("GET /api/peliculas - Debe retornar lista de películas con status 200")
    void debeRetornarListaDePeliculasConStatus200() throws Exception {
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

        when(peliculaService.obtenerTodas()).thenReturn(Arrays.asList(peliculaMock, pelicula2));

        // Act & Assert
        mockMvc.perform(get("/api/peliculas")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$._embedded.peliculaList").isArray())
                .andExpect(jsonPath("$._embedded.peliculaList[0].titulo").value("Inception"))
                .andExpect(jsonPath("$._embedded.peliculaList[1].titulo").value("Matrix"))
                .andExpect(jsonPath("$._links.self").exists());

        verify(peliculaService, times(1)).obtenerTodas();
    }

    // ===================== TEST 2 =====================
    @Test
    @DisplayName("GET /api/peliculas/{id} - Debe retornar película por ID con status 200")
    void debeRetornarPeliculaPorIdConStatus200() throws Exception {
        // Arrange
        when(peliculaService.obtenerPorId(1L)).thenReturn(Optional.of(peliculaMock));

        // Act & Assert
        mockMvc.perform(get("/api/peliculas/1")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.titulo").value("Inception"))
                .andExpect(jsonPath("$.director").value("Christopher Nolan"))
                .andExpect(jsonPath("$.genero").value("Ciencia Ficción"))
                .andExpect(jsonPath("$._links.self").exists())
                .andExpect(jsonPath("$._links.todas-las-peliculas").exists())
                .andExpect(jsonPath("$._links.actualizar").exists())
                .andExpect(jsonPath("$._links.eliminar").exists());

        verify(peliculaService, times(1)).obtenerPorId(1L);
    }

    // ===================== TEST 3 =====================
    @Test
    @DisplayName("GET /api/peliculas/{id} - Debe retornar 404 cuando no existe la película")
    void debeRetornar404CuandoPeliculaNoExiste() throws Exception {
        // Arrange
        when(peliculaService.obtenerPorId(99L)).thenReturn(Optional.empty());

        // Act & Assert
        mockMvc.perform(get("/api/peliculas/99")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());

        verify(peliculaService, times(1)).obtenerPorId(99L);
    }

    // ===================== TEST 4 =====================
    @Test
    @DisplayName("POST /api/peliculas - Debe crear película y retornar status 201")
    void debeCrearPeliculaYRetornarStatus201() throws Exception {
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

        when(peliculaService.guardar(any(Pelicula.class))).thenReturn(peliculaGuardada);

        // Act & Assert
        mockMvc.perform(post("/api/peliculas")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(nuevaPelicula)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(3))
                .andExpect(jsonPath("$.titulo").value("El Padrino"))
                .andExpect(jsonPath("$._links.self").exists());

        verify(peliculaService, times(1)).guardar(any(Pelicula.class));
    }

    // ===================== TEST 5 =====================
    @Test
    @DisplayName("PUT /api/peliculas/{id} - Debe actualizar película y retornar status 200")
    void debeActualizarPeliculaYRetornarStatus200() throws Exception {
        // Arrange
        Pelicula peliculaActualizada = Pelicula.builder()
                .id(1L)
                .titulo("Inception - Edición Especial")
                .director("Christopher Nolan")
                .genero("Ciencia Ficción")
                .anioEstreno(2010)
                .duracionMinutos(160)
                .sinopsis("Versión extendida.")
                .build();

        when(peliculaService.actualizar(eq(1L), any(Pelicula.class)))
                .thenReturn(Optional.of(peliculaActualizada));

        // Act & Assert
        mockMvc.perform(put("/api/peliculas/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(peliculaActualizada)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.titulo").value("Inception - Edición Especial"))
                .andExpect(jsonPath("$.duracionMinutos").value(160));

        verify(peliculaService, times(1)).actualizar(eq(1L), any(Pelicula.class));
    }

    // ===================== TEST 6 =====================
    @Test
    @DisplayName("DELETE /api/peliculas/{id} - Debe eliminar película y retornar status 204")
    void debeEliminarPeliculaYRetornarStatus204() throws Exception {
        // Arrange
        when(peliculaService.eliminar(1L)).thenReturn(true);

        // Act & Assert
        mockMvc.perform(delete("/api/peliculas/1"))
                .andExpect(status().isNoContent());

        verify(peliculaService, times(1)).eliminar(1L);
    }

    // ===================== TEST 7 =====================
    @Test
    @DisplayName("DELETE /api/peliculas/{id} - Debe retornar 404 si la película no existe")
    void debeRetornar404AlEliminarPeliculaNoExistente() throws Exception {
        // Arrange
        when(peliculaService.eliminar(99L)).thenReturn(false);

        // Act & Assert
        mockMvc.perform(delete("/api/peliculas/99"))
                .andExpect(status().isNotFound());

        verify(peliculaService, times(1)).eliminar(99L);
    }
}
