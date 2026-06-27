package com.soff.libreria_autonoma_soff.service;

import com.soff.libreria_autonoma_soff.model.Libro;
import com.soff.libreria_autonoma_soff.repository.LibroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LibroService {

    @Autowired
    private LibroRepository libroRepository;

    // Obtener todos los libros
    public List<Libro> obtenerTodo() {
        return libroRepository.findAll();
    }

    // Buscar un libro por ID
    public Optional<Libro> buscarPorId(Long id) {
        return libroRepository.findById(id);
    }

    // Crear un nuevo libro
    public Libro crearLibro(Libro libro) {
        return libroRepository.save(libro);
    }

    // Eliminar un libro
    public boolean eliminar(Long id) {
        if (libroRepository.existsById(id)) {
            libroRepository.deleteById(id);
            return true;
        }
        return false;
    }

    // Actualizar un libro
    public Optional<Libro> actualizar(Long id, Libro libroActualizado) {

        return libroRepository.findById(id).map(libro -> {

            libro.setTitulo(libroActualizado.getTitulo());
            libro.setIsbn(libroActualizado.getIsbn());
            libro.setPrecio(libroActualizado.getPrecio());
            libro.setFechaPublicacion(libroActualizado.getFechaPublicacion());

            // Actualizar relaciones
            libro.setAutor(libroActualizado.getAutor());
            libro.setCategorias(libroActualizado.getCategorias());

            return libroRepository.save(libro);
        });
    }
}