package com.ejemplo.literalura.controller;

import com.ejemplo.literalura.model.Libro;
import com.ejemplo.literalura.service.LibroService;
import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Autowired;

@Component
public class GutendexController {

    @Autowired
    private LibroService libroService;

    public void buscarYRegistrarLibro(String titulo) {
        // Simulación de API Gutendex (puedes reemplazar con RestTemplate después)
        if (titulo.equalsIgnoreCase("Pride")) {
            Libro libro = new Libro("Pride and Prejudice", "Austen, Jane", "EN", 6493, 1775);
            libroService.registrarLibro(libro);
            System.out.println("Libro registrado: " + libro);
        } else {
            System.out.println("Libro no encontrado en la API.");
        }
    }
}