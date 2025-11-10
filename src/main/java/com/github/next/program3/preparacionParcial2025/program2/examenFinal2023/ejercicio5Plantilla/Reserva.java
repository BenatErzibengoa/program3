package com.github.next.program3.preparacionParcial2025.program2.examenFinal2023.ejercicio5Plantilla;

public class Reserva {
    private String nombreCliente;
    private Restaurante restaurante;
    private int comensales;
    private String estado; // "pendiente" o "confirmada"

    public Reserva(String nombreCliente, Restaurante restaurante, int comensales) {
        this.nombreCliente = nombreCliente;
        this.restaurante = restaurante;
        this.comensales = comensales;
        this.estado = "pendiente";
    }

    public String getNombreCliente() { return nombreCliente; }
    public Restaurante getRestaurante() { return restaurante; }
    public int getComensales() { return comensales; }
    public String getEstado() { return estado; }

    public void setEstado(String estado) { this.estado = estado; }

    @Override
    public String toString() {
        return nombreCliente + " - " + restaurante.getNombre() + " (" + comensales + " personas, " + estado + ")";
    }
}
