package com.github.next.program3.hilos.crearHilos;

public class Metodo3 {
    public static void main(String[] args) {
        Thread hilo = new Thread(() -> {
            System.out.println(
                    "Hola desde un hilo anónimo"
            );
        });
        hilo.start();
        hilo.start();
    }
}