package com.github.next.program3.recursividad.Cartas;

import java.util.ArrayList;

public class Main {

	public static void main(String[] args) {
		ArrayList<Carta> baraja = new ArrayList<>();
	    baraja.add(new Carta("Corazones", "A"));
	    baraja.add(new Carta("Picas", "K"));
	    baraja.add(new Carta("Diamantes", "Q"));
	    baraja.add(new Carta("Tréboles", "J"));
	    
	    int n = 2;
        System.out.println("Todas las manos posibles de " + n + " cartas:");
        CombinacionesCartas.posiblesManos(n, baraja);

	}

}
