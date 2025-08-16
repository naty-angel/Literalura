package com.literatura.literalura.repository;

import com.literatura.literalura.principal.Autor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface AutorRepository extends JpaRepository<Autor, Long> {

    // Método que encuentra autores vivos en un año específico
    List<Autor> findByAnioNacimientoLessThanEqualAndAnioFallecimientoGreaterThanEqual(Integer anioNacimiento, Integer anioFallecimiento);

    // OTRA FORMA: Con una anotación @Query, a veces es más clara
    @Query("SELECT a FROM Autor a WHERE a.anioNacimiento <= :anio AND a.anioFallecimiento >= :anio")
    List<Autor> findAutoresVivosEnAnio(Integer anio);
}