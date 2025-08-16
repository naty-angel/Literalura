package com.literatura.literalura;

import com.literatura.literalura.principal.Autor;
import com.literatura.literalura.principal.Libro;
import com.literatura.literalura.repository.AutorRepository;
import com.literatura.literalura.repository.LibroRepository;
import com.literatura.literalura.model.RespuestaAPI;
import com.literatura.literalura.service.ConsumoAPI;
import com.literatura.literalura.service.ConvierteDatos;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Scanner;
import java.util.List;
import java.util.Optional;

@SpringBootApplication
public class LiteraluraApplication implements CommandLineRunner {

	@Autowired
	private LibroRepository LibroRepository;
	@Autowired
	private AutorRepository autorRepository;

	private final String URL_BASE = "https://gutendex.com/books/";
	private ConsumoAPI consumoAPI = new ConsumoAPI();
	private ConvierteDatos conversor = new ConvierteDatos();
	private Scanner teclado = new Scanner(System.in);

	public static void main(String[] args) {
		SpringApplication.run(LiteraluraApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		var opcion = -1;
		while (opcion != 0) {
			var menu = """
                    -------------------------------------
                    Elige una opción a través de su número:
                    1 - Buscar libro por título
                    2 - Listar libros registrados
                    3 - Listar autores registrados
                    4 - Listar autores vivos en un determinado año
                    5 - Listar libros por idioma
                    0 - Salir
                    -------------------------------------
                    """;
			System.out.println(menu);
			opcion = teclado.nextInt();
			teclado.nextLine();

			switch (opcion) {
				case 1:
					buscarLibroPorTitulo();
					break;
				case 2:
					listarLibrosRegistrados();
					break;
				case 3:
					listarAutoresRegistrados();
					break;
				case 4:
					listarAutoresVivosEnAnio();
					break;
				case 5:
					listarLibrosPorIdioma();
					break;
				case 0:
					System.out.println("Cerrando la aplicación...");
					break;
				default:
					System.out.println("Opción inválida.");
			}
		}
	}

	private void buscarLibroPorTitulo() {
		System.out.println("Escribe el nombre del libro que deseas buscar:");
		var nombreLibro = teclado.nextLine();
		var json = consumoAPI.obtenerDatos(URL_BASE + "?search=" + nombreLibro.replace(" ", "+"));
		var datos = conversor.obtenerDatos(json, RespuestaAPI.class);

		if (datos != null && !datos.getResultados().isEmpty()) {
			datos.getResultados().forEach(d -> {
				Libro libro = new Libro(d);

				Optional<Libro> libroExistente = LibroRepository.findByTituloIgnoreCase(libro.getTitulo());

				if (libroExistente.isPresent()) {
					System.out.println("El libro '" + libro.getTitulo() + "' ya existe en la base de datos. No se guardará de nuevo.");
				} else {
					LibroRepository.save(libro);
					System.out.println("Libro guardado exitosamente:");
					// AÑADE ESTA LÍNEA PARA VER LA INFORMACIÓN COMPLETA
					System.out.println(libro);
				}
			});
		} else {
			System.out.println("No se encontraron libros para el título especificado.");
		}
	}

	private void listarLibrosRegistrados() {
		List<Libro> libros = LibroRepository.findAll();
		libros.forEach(System.out::println);
	}

	private void listarAutoresRegistrados() {
		List<Autor> autores = autorRepository.findAll();
		autores.forEach(System.out::println);
	}

	private void listarAutoresVivosEnAnio() {
		System.out.println("Ingresa el año que deseas buscar:");
		var anio = teclado.nextInt();
		teclado.nextLine();
		List<Autor> autores = autorRepository.findAutoresVivosEnAnio(anio);
		if (!autores.isEmpty()) {
			autores.forEach(System.out::println);
		} else {
			System.out.println("No se encontraron autores vivos en ese año.");
		}
	}

	private void listarLibrosPorIdioma() {
		System.out.println("Ingresa el idioma para buscar los libros:");
		System.out.println("en - Inglés");
		System.out.println("es - Español");
		System.out.println("fr - Francés");
		System.out.println("pt - Portugués");
		System.out.print("Tu opción: ");
		var idioma = teclado.nextLine();

		List<Libro> libros = LibroRepository.findByIdioma(idioma);
		if (!libros.isEmpty()) {
			libros.forEach(System.out::println);
		} else {
			System.out.println("No se encontraron libros para el idioma especificado.");
		}
	}
}