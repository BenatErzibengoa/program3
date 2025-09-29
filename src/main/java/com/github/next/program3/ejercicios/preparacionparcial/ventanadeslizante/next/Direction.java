package com.github.next.program3.ejercicios.preparacionparcial.ventanadeslizante.next;

public enum Direction {
    UP("↑"), DOWN("↓"), RIGHT("→"), LEFT("←");

    private final String text;

    Direction(String text) {
        this.text = text;
    }

    public String getText() {
        return this.text;
    }
}
