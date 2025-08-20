package com.ejemplo.literalura.controller;

import com.ejemplo.literalura.model.Libro;
import com.ejemplo.literalura.service.LibroService;
import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;
import java.util.Scanner;
import com.ejemplo.literalura.service.AutorService;

@Component
public class ConsolaController {

    @Autowired
    private LibroService libroService;

    @Autowired
    private GutendexController gutendexController;

    @Autowired
    private AutorService autorService; // <- Asegúrate de agregar esto

    public void iniciar() {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n--- MENÚ LITERALURA ---");
            System.out.println("1. Buscar libro por título");
            System.out.println("2. Listar libros");
            System.out.println("3. Listar libros por idioma");
            System.out.println("4. Listar autores vivos en un año");
            System.out.println("5. Listar todos los autores");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            int opcion = sc.nextInt(); sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese el título del libro: ");
                    String titulo = sc.nextLine();
                    gutendexController.buscarYRegistrarLibro(titulo);
                    break;
                case 2:
                    libroService.listarLibros().forEach(System.out::println);
                    break;
                case 3:
                    System.out.print("Ingrese idioma (ES, EN, FR, PT): ");
                    String idioma = sc.nextLine();
                    libroService.listarPorIdioma(idioma).forEach(System.out::println);
                    break;
                case 4:
                    System.out.print("Ingrese año: ");
                    int año = sc.nextInt(); sc.nextLine();
                    autorService.listarAutoresVivosEn(año).forEach(System.out::println);
                    break;
                case 5:
                    autorService.listarAutores().forEach(System.out::println);
                    break;
                case 0:
                    System.out.println("Saliendo...");
                    return;
                default:
                    System.out.println("Opción inválida.");
            }
        }
    }
}