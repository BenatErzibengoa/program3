package com.github.next.program3.hilos.crearHilos;

class MiHilo extends Thread {
    @Override
    public void run() {
        System.out.println("Hola desde el hilo: "
                + this.getName()); // *
    }
}
public class Metodo1 {
    public static void main(String[] args) {
        MiHilo hilo1 = new MiHilo();
        MiHilo hilo2 = new MiHilo();

// Ejecución del nuevo hilo
        hilo1.start();
        hilo2.start();
    }
}