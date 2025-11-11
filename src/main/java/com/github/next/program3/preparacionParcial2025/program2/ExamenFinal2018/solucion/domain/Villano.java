package com.github.next.program3.preparacionParcial2025.program2.ExamenFinal2018.solucion.domain;

public class Villano extends Personaje {
	private String arma;

	public Villano(String nombre, int vida, String arma) {
		super(nombre, vida);
		this.arma = arma;
	}

	public String getArma() {
		return arma;
	}

	public void setArma(String arma) {
		this.arma = arma;
	}
}