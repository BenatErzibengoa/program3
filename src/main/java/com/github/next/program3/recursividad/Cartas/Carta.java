package com.github.next.program3.recursividad.Cartas;

public class Carta {
    private String palo;
    private String valor;

    public Carta(String palo, String valor) {
        this.palo = palo;
        this.valor = valor;
    }

    @Override
    public String toString() {
        return valor + " de " + palo;
    }
}
