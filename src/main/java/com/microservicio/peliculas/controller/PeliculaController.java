package com.microservicio.peliculas.controller;

import com.microservicio.peliculas.model.Pelicula;
import com.microservicio.peliculas.service.PeliculaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.Link;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@RestController
@RequestMapping("/api/peliculas")
public class PeliculaController {

    @Autowired
    private PeliculaService peliculaService;

    // ===================== GET ALL =====================
    @GetMapping
    public ResponseEntity<CollectionModel<EntityModel<Pelicula>>> obtenerTodas() {
        List<EntityModel<Pelicula>> peliculas = peliculaService.obtenerTodas()
                .stream()
                .map(p -> EntityModel.of(p,
                        linkTo(methodOn(PeliculaController.class).obtenerPorId(p.getId())).withSelfRel(),
                        linkTo(methodOn(PeliculaController.class).obtenerTodas()).withRel("peliculas"),
                        linkTo(methodOn(PeliculaController.class).actualizar(p.getId(), null)).withRel("actualizar"),
                        linkTo(methodOn(PeliculaController.class).eliminar(p.getId())).withRel("eliminar")
                ))
                .collect(Collectors.toList());

        Link selfLink = linkTo(methodOn(PeliculaController.class).obtenerTodas()).withSelfRel();
        return ResponseEntity.ok(CollectionModel.of(peliculas, selfLink));
    }

    // ===================== GET BY ID =====================
    @GetMapping("/{id}")
    public ResponseEntity<EntityModel<Pelicula>> obtenerPorId(@PathVariable Long id) {
        return peliculaService.obtenerPorId(id)
                .map(pelicula -> {
                    EntityModel<Pelicula> model = EntityModel.of(pelicula,
                            linkTo(methodOn(PeliculaController.class).obtenerPorId(id)).withSelfRel(),
                            linkTo(methodOn(PeliculaController.class).obtenerTodas()).withRel("todas-las-peliculas"),
                            linkTo(methodOn(PeliculaController.class).actualizar(id, null)).withRel("actualizar"),
                            linkTo(methodOn(PeliculaController.class).eliminar(id)).withRel("eliminar")
                    );
                    return ResponseEntity.ok(model);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // ===================== POST =====================
    @PostMapping
    public ResponseEntity<EntityModel<Pelicula>> crear(@Valid @RequestBody Pelicula pelicula) {
        Pelicula nueva = peliculaService.guardar(pelicula);
        EntityModel<Pelicula> model = EntityModel.of(nueva,
                linkTo(methodOn(PeliculaController.class).obtenerPorId(nueva.getId())).withSelfRel(),
                linkTo(methodOn(PeliculaController.class).obtenerTodas()).withRel("todas-las-peliculas"),
                linkTo(methodOn(PeliculaController.class).actualizar(nueva.getId(), null)).withRel("actualizar"),
                linkTo(methodOn(PeliculaController.class).eliminar(nueva.getId())).withRel("eliminar")
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(model);
    }

    // ===================== PUT =====================
    @PutMapping("/{id}")
    public ResponseEntity<EntityModel<Pelicula>> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody Pelicula pelicula) {
        return peliculaService.actualizar(id, pelicula)
                .map(actualizada -> {
                    EntityModel<Pelicula> model = EntityModel.of(actualizada,
                            linkTo(methodOn(PeliculaController.class).obtenerPorId(id)).withSelfRel(),
                            linkTo(methodOn(PeliculaController.class).obtenerTodas()).withRel("todas-las-peliculas"),
                            linkTo(methodOn(PeliculaController.class).eliminar(id)).withRel("eliminar")
                    );
                    return ResponseEntity.ok(model);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // ===================== DELETE =====================
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (peliculaService.eliminar(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    // ===================== GET BY GENERO =====================
    @GetMapping("/genero/{genero}")
    public ResponseEntity<CollectionModel<EntityModel<Pelicula>>> buscarPorGenero(@PathVariable String genero) {
        List<EntityModel<Pelicula>> peliculas = peliculaService.buscarPorGenero(genero)
                .stream()
                .map(p -> EntityModel.of(p,
                        linkTo(methodOn(PeliculaController.class).obtenerPorId(p.getId())).withSelfRel(),
                        linkTo(methodOn(PeliculaController.class).obtenerTodas()).withRel("todas-las-peliculas"),
                        linkTo(methodOn(PeliculaController.class).actualizar(p.getId(), null)).withRel("actualizar"),
                        linkTo(methodOn(PeliculaController.class).eliminar(p.getId())).withRel("eliminar")
                ))
                .collect(Collectors.toList());

        Link selfLink = linkTo(methodOn(PeliculaController.class).buscarPorGenero(genero)).withSelfRel();
        return ResponseEntity.ok(CollectionModel.of(peliculas, selfLink));
    }

    // ===================== GET BY TITULO =====================
    @GetMapping("/buscar")
    public ResponseEntity<CollectionModel<EntityModel<Pelicula>>> buscarPorTitulo(@RequestParam String titulo) {
        List<EntityModel<Pelicula>> peliculas = peliculaService.buscarPorTitulo(titulo)
                .stream()
                .map(p -> EntityModel.of(p,
                        linkTo(methodOn(PeliculaController.class).obtenerPorId(p.getId())).withSelfRel(),
                        linkTo(methodOn(PeliculaController.class).obtenerTodas()).withRel("todas-las-peliculas"),
                        linkTo(methodOn(PeliculaController.class).actualizar(p.getId(), null)).withRel("actualizar"),
                        linkTo(methodOn(PeliculaController.class).eliminar(p.getId())).withRel("eliminar")
                ))
                .collect(Collectors.toList());

        Link selfLink = linkTo(methodOn(PeliculaController.class).buscarPorTitulo(titulo)).withSelfRel();
        return ResponseEntity.ok(CollectionModel.of(peliculas, selfLink));
    }
}
