package com.ejemplo.literalura.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class Autor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private int añoNacimiento;
    private int añoFallecimiento; // 0 si sigue vivo

    @OneToMany(mappedBy = "autor", cascade = CascadeType.ALL)
    private List<Libro> libros; // Opcional, si querés vincular libros

    public Autor() {}

    public Autor(String nombre, int añoNacimiento, int añoFallecimiento) {
        this.nombre = nombre;
        this.añoNacimiento = añoNacimiento;
        this.añoFallecimiento = añoFallecimiento;
    }

    @Override
    public String toString() {
        String estado = (añoFallecimiento == 0) ? "Vivo" : "Fallecido";
        return nombre + " (" + añoNacimiento + " - " + ((añoFallecimiento==0)?"-":añoFallecimiento) + "), " + estado;
    }

    // Getters y setters...
}