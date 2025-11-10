package com.github.next.program3.preparacionParcial2025.program2.examenFinal2023.ejercicio5Plantilla;

public class Restaurante {
    private String nombre;
    private int capacidad;
    private int ocupacionActual;

    public Restaurante(String nombre, int capacidad) {
        this.nombre = nombre;
        this.capacidad = capacidad;
        this.ocupacionActual = 0;
    }

    public String getNombre() { return nombre; }
    public int getCapacidad() { return capacidad; }
    public int getOcupacionActual() { return ocupacionActual; }

    public boolean hayCapacidad(int comensales) {
        return ocupacionActual + comensales <= capacidad;
    }

    public void ocupar(int comensales) {
        ocupacionActual += comensales;
    }

    public void liberar(int comensales) {
        ocupacionActual -= comensales;
        if (ocupacionActual < 0) ocupacionActual = 0;
    }

    @Override
    public String toString() {
        return nombre + " (" + ocupacionActual + "/" + capacidad + ")";
    }
}
