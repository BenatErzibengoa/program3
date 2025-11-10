package com.github.next.program3.preparacionParcial2025.program2.examenFinal2023.ejercicio5Plantilla;

import java.util.ArrayList;
import java.util.List;

public class DeustuZentroa {
    private static List<Reserva> reservas = new ArrayList<>();

    public static void addReserva(Reserva r) {
        reservas.add(r);
    }

    public static void removeReserva(Reserva r) {
        reservas.remove(r);
    }

    public static List<Reserva> getReservasConfirmadas() {
        List<Reserva> confirmadas = new ArrayList<>();
        for (Reserva r : reservas) {
            if (r.getEstado().equals("confirmada"))
                confirmadas.add(r);
        }
        return confirmadas;
    }

    public static List<Reserva> getTodas() {
        return reservas;
    }
}
