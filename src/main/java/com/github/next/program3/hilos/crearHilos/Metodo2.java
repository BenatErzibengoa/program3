package com.github.next.program3.hilos.crearHilos;

class MiRunnable implements Runnable {
    @Override
    public void run() {
        System.out.println(
                "Hola desde el hilo con Runnable. Nombre del hilo : " + Thread.currentThread().getName()
        );
    }
}
public class Metodo2 {
    public static void main(String[] args) {
        MiRunnable runnable = new MiRunnable();

        Thread hilo1 = new Thread(runnable);
        Thread hilo2 = new Thread(runnable);

        hilo1.start();
        hilo2.start();
    }
}

