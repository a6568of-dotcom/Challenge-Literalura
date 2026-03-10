package com.alura.literalura.principal;

import com.alura.literalura.service.LibroService;

import java.util.Scanner;

public class Principal {

    private Scanner teclado = new Scanner(System.in);
    private LibroService libroService;

    public Principal(LibroService libroService) {
        this.libroService = libroService;
    }

    public void muestraElMenu() {
        var opcion = -1;

        while (opcion != 0) {
            var menu = """
                    
                    ***** LITERALURA *****
                    
                    1 - Buscar libro por título
                    2 - Listar libros registrados
                    3 - Listar autores registrados
                    4 - Listar autores vivos en un determinado año
                    5 - Listar libros por idioma
                    6 - Mostrar cantidad de libros por idioma
                    0 - Salir
                    """;

            System.out.println(menu);
            opcion = teclado.nextInt();
            teclado.nextLine();

            switch (opcion) {
                case 1:
                    System.out.println("Escribe el nombre del libro que deseas buscar:");
                    var titulo = teclado.nextLine();
                    libroService.buscarLibroPorTitulo(titulo);
                    break;
                case 2:
                    libroService.listarLibros();
                    break;
                case 3:
                    libroService.listarAutores();
                    break;
                case 4:
                    System.out.println("Escribe el año que deseas consultar:");
                    var anio = teclado.nextInt();
                    teclado.nextLine();
                    libroService.listarAutoresVivosEnAnio(anio);
                    break;
                case 5:
                    System.out.println("Escribe el idioma para buscar libros:");
                    var idioma = teclado.nextLine();
                    libroService.listarLibrosPorIdioma(idioma);
                    break;
                case 6:
                    System.out.println("Escribe el idioma para contar libros:");
                    var idiomaCantidad = teclado.nextLine();
                    libroService.mostrarCantidadLibrosPorIdioma(idiomaCantidad);
                    break;
                case 0:
                    System.out.println("Cerrando la aplicación...");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        }
    }
}