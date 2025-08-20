package com.ejemplo.literalura.model;

import jakarta.persistence.*;

@Entity
public class Libro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;
    private String autor;
    private String idioma;
    private int descargas;
    private int añoNacimientoAutor;

    public Libro() {}

    public Libro(String titulo, String autor, String idioma, int descargas, int añoNacimientoAutor) {
        this.titulo = titulo;
        this.autor = autor;
        this.idioma = idioma;
        this.descargas = descargas;
        this.añoNacimientoAutor = añoNacimientoAutor;
    }

    @Override
    public String toString() {
        return titulo + " - " + autor + " (" + idioma + "), descargas: " + descargas;
    }

    // Getters y setters...
    public String getTitulo() {
        return titulo;
    }
}