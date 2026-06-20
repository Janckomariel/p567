package com.example.demo.controller;

import com.example.demo.model.Pelicula;
import com.example.demo.service.PeliculaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/peliculas")
@CrossOrigin(origins = "*")
public class PeliculaController {

    private final PeliculaService peliculaService;

    public PeliculaController(PeliculaService peliculaService) {
        this.peliculaService = peliculaService;
    }

    @GetMapping
    public List<Pelicula> obtenerTodos() {
        return peliculaService.obtenerTodos();
    }

    @PostMapping
    public Pelicula agregar(@RequestBody Pelicula pelicula) {
        return peliculaService.agregar(pelicula);
    }

    @PutMapping("/{id}")
    public Pelicula actualizar(@PathVariable Long id,
                               @RequestBody Pelicula pelicula) {

        return peliculaService.actualizar(id, pelicula);
    }

    @DeleteMapping("/{id}")
    public String eliminar(@PathVariable Long id) {

        boolean eliminado = peliculaService.eliminar(id);

        return eliminado
                ? "Película eliminada"
                : "Película no encontrada";
    }
}