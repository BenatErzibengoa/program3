package com.github.next.program3.preparacionParcial2025.program3.parcial2025.gui;

import javax.swing.SwingUtilities;


public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            VentanaPrincipal main = new VentanaPrincipal();
            main.setLocationRelativeTo(null);
            main.setVisible(true);
        });
    }
}
