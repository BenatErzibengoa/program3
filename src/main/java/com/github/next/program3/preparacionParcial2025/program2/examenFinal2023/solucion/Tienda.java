package com.github.next.program3.preparacionParcial2025.program2.examenFinal2023.solucion;

/**
 * Modelo simple para una Tienda.
 */
public class Tienda {
    private int id; // 0 o -1 indica no persistido todavía
    private String nombre;
    private String tipo;
    private double area;

    public Tienda() {
        this("", "", 0.0);
    }

    public Tienda(String nombre, String tipo, double area) {
        this.id = id;
        this.nombre = nombre;
        this.tipo = tipo;
        this.area = area;
    }

    // getters y setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public double getArea() { return area; }
    public void setArea(double area) { this.area = area; }

    @Override
    public String toString() {
        // Texto que aparecerá en la lista
        return String.format("%s (tipo: %s, %.1f m2)%s",
                nombre,
                tipo == null || tipo.isEmpty() ? "—" : tipo,
                area,
                id > 0 ? " [id=" + id + "]" : ""
        );
    }
}

