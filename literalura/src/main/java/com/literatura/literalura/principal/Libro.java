package com.literatura.literalura.principal;

import com.literatura.literalura.model.DatosAutor;
import com.literatura.literalura.model.DatosLibro;
import jakarta.persistence.*;

import java.util.List;
import java.util.stream.Collectors;

@Entity
@Table(name = "libros")
public class Libro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String titulo;
    private String idioma;
    private Integer numeroDescargas;

    @ManyToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private Autor autor;

    public Libro() {}

    public Libro(DatosLibro datosLibro) {
        this.titulo = datosLibro.getTitulo();
        // Verifica si la lista de idiomas no está vacía antes de acceder
        if (datosLibro.getIdiomas() != null && !datosLibro.getIdiomas().isEmpty()) {
            this.idioma = datosLibro.getIdiomas().get(0);
        }
        this.numeroDescargas = datosLibro.getNumeroDescargas();
        if (datosLibro.getAutores() != null && !datosLibro.getAutores().isEmpty()) {
            DatosAutor datosAutor = datosLibro.getAutores().get(0);
            this.autor = new Autor(datosAutor);
        }
    }

    // Getters y Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getIdioma() {
        return idioma;
    }

    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }

    public Integer getNumeroDescargas() {
        return numeroDescargas;
    }

    public void setNumeroDescargas(Integer numeroDescargas) {
        this.numeroDescargas = numeroDescargas;
    }

    public Autor getAutor() {
        return autor;
    }

    public void setAutor(Autor autor) {
        this.autor = autor;
    }

    // Método toString

    @Override
    public String toString() {
        return "---------- LIBRO ----------" +
                "\nTítulo: " + titulo +
                "\nAutor: " + (autor != null ? autor.getNombre(): "Desconocido") +
                "\nIdioma: " + idioma +
                "\nNúmero de descargas: " + numeroDescargas +
                "\n---------------------------";
    }
}