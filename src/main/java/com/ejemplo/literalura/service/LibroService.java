package com.ejemplo.literalura.service;

import com.ejemplo.literalura.model.Libro;
import com.ejemplo.literalura.repository.LibroRepository;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;

@Service
public class LibroService {

    @Autowired
    private LibroRepository libroRepository;

    public Libro registrarLibro(Libro libro) {
        if (libroRepository.findByTitulo(libro.getTitulo()).isPresent()) {
            System.out.println("El libro ya existe en la base de datos.");
            return null;
        }
        return libroRepository.save(libro);
    }

    public List<Libro> listarLibros() {
        return libroRepository.findAll();
    }

    public List<Libro> listarPorIdioma(String idioma) {
        return libroRepository.findByIdioma(idioma);
    }
}