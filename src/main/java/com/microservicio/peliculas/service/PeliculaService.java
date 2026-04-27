package com.microservicio.peliculas.service;

import com.microservicio.peliculas.model.Pelicula;
import com.microservicio.peliculas.repository.PeliculaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PeliculaService {

    @Autowired
    private PeliculaRepository peliculaRepository;

    public List<Pelicula> obtenerTodas() {
        return peliculaRepository.findAll();
    }

    public Optional<Pelicula> obtenerPorId(Long id) {
        return peliculaRepository.findById(id);
    }

    public Pelicula guardar(Pelicula pelicula) {
        return peliculaRepository.save(pelicula);
    }

    public Optional<Pelicula> actualizar(Long id, Pelicula peliculaActualizada) {
        return peliculaRepository.findById(id).map(existente -> {
            existente.setTitulo(peliculaActualizada.getTitulo());
            existente.setDirector(peliculaActualizada.getDirector());
            existente.setGenero(peliculaActualizada.getGenero());
            existente.setAnioEstreno(peliculaActualizada.getAnioEstreno());
            existente.setDuracionMinutos(peliculaActualizada.getDuracionMinutos());
            existente.setSinopsis(peliculaActualizada.getSinopsis());
            return peliculaRepository.save(existente);
        });
    }

    public boolean eliminar(Long id) {
        if (peliculaRepository.existsById(id)) {
            peliculaRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public List<Pelicula> buscarPorGenero(String genero) {
        return peliculaRepository.findByGenero(genero);
    }

    public List<Pelicula> buscarPorTitulo(String titulo) {
        return peliculaRepository.findByTituloContainingIgnoreCase(titulo);
    }
}
