package com.github.next.program3.preparacionParcial2025.program3.hilos.cuentabancaria;


public class CuentaBancariaSolucion {
    private double saldo = 1000.0;

    /**
     * Método que simula la verificación del saldo
     * @param cantidad
     * @return cantidad verificada
     */
    public double verificarSaldo(double cantidad) {
    	try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return cantidad;
    }
    
    /**
     * Método depositar dinero en la cuenta. Actualiza el saldo verificado
     * @param cantidad
     * @return void
     */
    public synchronized void depositar(double cantidad) {
        System.out.println("Realizando depósito de " + cantidad + " euros.");
        double saldoVerificado = verificarSaldo(cantidad);
        saldo += saldoVerificado;
        System.out.println("Saldo después del depósito: " + saldo + " euros.");
    }

    /**
     * Método retirar dinero de la cuenta. Actualiza el saldo verificado
     * @param cantidad
     * @return void
     */
    public synchronized void retirar(double cantidad) {
        if (saldo >= cantidad) {
            System.out.println("Realizando retiro de " + cantidad + " euros.");
            double saldoVerificado = verificarSaldo(cantidad);
            saldo -= saldoVerificado;
            System.out.println("Saldo después del retiro: " + saldo + " euros.");
        } else {
            System.out.println("Saldo insuficiente para realizar el retiro de " + cantidad + " euros.");
        }
    }
    /**
     * Función que obtiene el saldo de la cuenta
     * @return saldo
     */
    public double obtenerSaldo() {
        return saldo;
    }
    
    /**
     * Función Main que simula las operaciones
     * Crea un thread uno que deposita 200 euros varias veces
     * Crea otro thread que retira 150 euros varias veces
     * Imprime el saldo después de todas las operaciones
     * @param args
     */
    public static void main(String[] args) {
        CuentaBancariaSolucion cuenta = new CuentaBancariaSolucion();

        Thread hiloDeposito = new Thread() {
        	@Override
            public void run() {
	            for (int i = 0; i < 20; i++) {
	                cuenta.depositar(100);
	                try {
	                    Thread.sleep(100);
	                } catch (InterruptedException e) {
	                    e.printStackTrace();
	                }
	            }
        	 }
        };

        Thread hiloRetiro = new Thread(() -> {
            for (int i = 0; i < 10; i++) {
                cuenta.retirar(100);
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });

        hiloDeposito.start();
        hiloRetiro.start();

        try {
            hiloDeposito.join();
            hiloRetiro.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Saldo final: " + cuenta.obtenerSaldo() + " euros.");
    }
}