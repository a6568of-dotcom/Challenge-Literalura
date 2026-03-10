package com.alura.literalura.service;

import com.alura.literalura.entity.Autor;
import com.alura.literalura.entity.Libro;
import com.alura.literalura.model.DatosAutor;
import com.alura.literalura.model.DatosLibro;
import com.alura.literalura.model.DatosRespuesta;
import com.alura.literalura.repository.AutorRepository;
import com.alura.literalura.repository.LibroRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LibroService {

    private static final String URL_BASE = "https://gutendex.com/books/?search=";

    private final LibroRepository libroRepository;
    private final AutorRepository autorRepository;
    private final ConsumoAPI consumoAPI;
    private final ConvierteDatos conversor;

    public LibroService(LibroRepository libroRepository, AutorRepository autorRepository) {
        this.libroRepository = libroRepository;
        this.autorRepository = autorRepository;
        this.consumoAPI = new ConsumoAPI();
        this.conversor = new ConvierteDatos();
    }

    public void buscarLibroPorTitulo(String tituloBuscado) {
        String url = URL_BASE + tituloBuscado.replace(" ", "%20");
        String json = consumoAPI.obtenerDatos(url);
        DatosRespuesta respuesta = conversor.obtenerDatos(json, DatosRespuesta.class);

        List<DatosLibro> libros = respuesta.libros();

        if (libros == null || libros.isEmpty()) {
            System.out.println("Libro no encontrado.");
            return;
        }

        DatosLibro datosLibro = libros.get(0);

        if (libroRepository.existsByTituloIgnoreCase(datosLibro.titulo())) {
            System.out.println("El libro ya está registrado.");
            return;
        }

        Autor autorGuardado = null;

        if (datosLibro.autores() != null && !datosLibro.autores().isEmpty()) {
            DatosAutor datosAutor = datosLibro.autores().get(0);

            Optional<Autor> autorExistente =
                    autorRepository.findByNombreIgnoreCase(datosAutor.nombre());

            if (autorExistente.isPresent()) {
                autorGuardado = autorExistente.get();
            } else {
                Autor nuevoAutor = new Autor(
                        datosAutor.nombre(),
                        datosAutor.fechaNacimiento(),
                        datosAutor.fechaFallecimiento()
                );
                autorGuardado = autorRepository.save(nuevoAutor);
            }
        }

        String idioma = "Desconocido";
        if (datosLibro.idiomas() != null && !datosLibro.idiomas().isEmpty()) {
            idioma = datosLibro.idiomas().get(0);
        }

        Libro libro = new Libro(
                datosLibro.titulo(),
                autorGuardado,
                idioma,
                datosLibro.numeroDescargas()
        );

        libroRepository.save(libro);

        System.out.println("Libro guardado correctamente:");
        System.out.println(libro);
    }

    public void listarLibros() {
        List<Libro> libros = libroRepository.findAll();

        if (libros.isEmpty()) {
            System.out.println("No hay libros registrados.");
            return;
        }

        libros.forEach(System.out::println);
    }

    public void listarLibrosPorIdioma(String idioma) {
        List<Libro> libros = libroRepository.findByIdiomaIgnoreCase(idioma);

        if (libros.isEmpty()) {
            System.out.println("No se encontraron libros en ese idioma.");
            return;
        }

        libros.forEach(System.out::println);
    }

    public void listarAutores() {
        List<Autor> autores = autorRepository.findAll();

        if (autores.isEmpty()) {
            System.out.println("No hay autores registrados.");
            return;
        }

        autores.forEach(System.out::println);
    }

    public void listarAutoresVivosEnAnio(Integer anio) {
        List<Autor> autoresConFallecimiento =
                autorRepository.findByFechaNacimientoLessThanEqualAndFechaFallecimientoGreaterThanEqual(anio, anio);

        List<Autor> autoresSinFallecimiento =
                autorRepository.findByFechaNacimientoLessThanEqualAndFechaFallecimientoIsNull(anio);

        autoresConFallecimiento.addAll(autoresSinFallecimiento);

        if (autoresConFallecimiento.isEmpty()) {
            System.out.println("No se encontraron autores vivos en ese año.");
            return;
        }

        autoresConFallecimiento.forEach(System.out::println);
    }

    public void mostrarCantidadLibrosPorIdioma(String idioma) {
        List<Libro> libros = libroRepository.findByIdiomaIgnoreCase(idioma);

        long cantidad = libros.stream().count();

        System.out.println("Cantidad de libros en " + idioma + ": " + cantidad);
    }
}