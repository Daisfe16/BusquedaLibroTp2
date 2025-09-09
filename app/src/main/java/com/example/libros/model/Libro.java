package com.example.libros.model;

public class Libro {
    private String titulo;
    private String autor;
    private String descripcion;
    private int imagenResId;

    public Libro(String titulo, String autor, String descripcion, int imagenResId) {
        this.titulo = titulo;
        this.autor = autor;
        this.descripcion = descripcion;
        this.imagenResId = imagenResId;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public int getImagenResId() {
        return imagenResId;
    }
}
