package com.github.next.program3.preparacionParcial2025.program3.parcial2025.datos;


public class Mercenario extends Personaje{
	private String nave;

	public Mercenario(String nombre, int vida, String nave) {
		super(nombre, vida);
		this.nave = nave;
	}

	public String getNave() {
		return nave;
	}

	public void setNave(String nave) {
		this.nave = nave;
	}
	

}
