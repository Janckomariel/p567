package com.example.demo.service;

import com.example.demo.model.Pelicula;
import com.example.demo.repository.PeliculaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PeliculaService {

    private final PeliculaRepository peliculaRepository;

    public PeliculaService(PeliculaRepository peliculaRepository) {
        this.peliculaRepository = peliculaRepository;
    }

    public List<Pelicula> obtenerTodos() {
        return peliculaRepository.findAll();
    }

    public Pelicula agregar(Pelicula pelicula) {
        return peliculaRepository.save(pelicula);
    }

    public Pelicula actualizar(Long id, Pelicula peliculaActualizada) {
        peliculaActualizada.setId(id);
        return peliculaRepository.save(peliculaActualizada);
    }

    public boolean eliminar(Long id) {

        if (peliculaRepository.existsById(id)) {

            peliculaRepository.deleteById(id);

            return true;
        }

        return false;
    }
}