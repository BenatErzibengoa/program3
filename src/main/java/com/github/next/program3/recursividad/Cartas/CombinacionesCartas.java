package com.github.next.program3.recursividad.Cartas;

import java.util.ArrayList;
import java.util.List;

public class CombinacionesCartas {

    public static void posiblesManos(int n, ArrayList<Carta> baraja) {
        List<Carta> manoActual = new ArrayList<>();
        generarCombinaciones(0, n, baraja, manoActual);
    }
    private static void generarCombinaciones(int index, int n, ArrayList<Carta> baraja, List<Carta> manoActual) {
        if (manoActual.size() == n) {
            System.out.println(manoActual);
            return;
        }
        if (index >= baraja.size()) {
            return;
        }
        // Tomar la carta en posición index
        manoActual.add(baraja.get(index));
        generarCombinaciones(index + 1, n, baraja, manoActual);

        // No tomar la carta
        manoActual.remove(manoActual.size() - 1);
        generarCombinaciones(index + 1, n, baraja, manoActual);
    }
}
