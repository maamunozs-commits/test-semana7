package com.microservicio.peliculas.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@Table(name = "peliculas")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Pelicula {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El título no puede estar vacío")
    @Column(nullable = false)
    private String titulo;

    @NotBlank(message = "El director no puede estar vacío")
    @Column(nullable = false)
    private String director;

    @NotBlank(message = "El género no puede estar vacío")
    private String genero;

    @Min(value = 1888, message = "El año debe ser mayor a 1888")
    @Max(value = 2100, message = "El año no es válido")
    @Column(name = "anio_estreno")
    private int anioEstreno;

    @DecimalMin(value = "0.0", message = "La duración no puede ser negativa")
    @Column(name = "duracion_minutos")
    private int duracionMinutos;

    private String sinopsis;
}
