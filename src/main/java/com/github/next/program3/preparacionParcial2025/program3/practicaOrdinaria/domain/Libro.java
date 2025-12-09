package com.github.next.program3.preparacionParcial2025.program3.practicaOrdinaria.domain;

public class Libro extends Producto {
    private String autor;
    private int paginas;

    public Libro(String nombre, double precio, int stock, String autor, int paginas) {
        super(nombre, precio, stock);
        this.autor = autor;
        this.paginas = paginas;
    }

    public String getAutor() { return autor; }
    public int getPaginas() { return paginas; }
    
    public void setAutor(String autor) { this.autor = autor; }
    public void setPaginas(int paginas) { this.paginas = paginas; }

    @Override
    public String getDescripcion() {
        return "Libro de " + autor + ", " + paginas + " páginas.";
    }
}
