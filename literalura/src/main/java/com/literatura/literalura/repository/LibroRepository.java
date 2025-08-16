package com.literatura.literalura.repository;

import com.literatura.literalura.principal.Libro;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface LibroRepository extends JpaRepository<Libro, Long> {

    // NUEVO MÉTODO AGREGADO para buscar por título (insensible a mayúsculas/minúsculas)
    Optional<Libro> findByTituloIgnoreCase(String titulo);

    // Método que encuentra libros por idioma
    List<Libro> findByIdioma(String idioma);
}