package com.github.next.program3.preparacionParcial2025.program3.practicaOrdinaria.domain;

public class Pelicula extends Producto {
    private String director;
    private String genero;

    public Pelicula(String nombre, double precio, int stock, String director, String genero) {
        super(nombre, precio, stock);
        this.director = director;
        this.genero = genero;
    }

    public String getDirector() { return director; }
    public String getGenero() { return genero; }
    
    public void setDirector(String director) { this.director = director; }
    public void setGenero(String genero) { this.genero = genero; }

    @Override
    public String getDescripcion() {
        return "Película de " + genero + " dirigida por " + director + ".";
    }
}
