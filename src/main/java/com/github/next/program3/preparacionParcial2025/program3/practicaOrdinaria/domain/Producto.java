package com.github.next.program3.preparacionParcial2025.program3.practicaOrdinaria.domain;

public abstract class Producto {
    private String nombre;
    private double precio;
    private int stock;
    private String[] tags; 


    public Producto(String nombre, double precio, int stock) {
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
        this.tags = new String[2]; 
    }

    public String getNombre() { return nombre; }
    public double getPrecio() { return precio; }
    public int getStock() { return stock; }
    public String[] getTags() { return tags; }


    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setPrecio(double precio) { this.precio = precio; }
    public void setStock(int stock) { this.stock = stock; }
    public void setTags(String[] tags) { this.tags = tags; }
    
    public abstract String getDescripcion();

    @Override
    public String toString() {
        return nombre + " (" + getClass().getSimpleName() + ")";
    }
}
