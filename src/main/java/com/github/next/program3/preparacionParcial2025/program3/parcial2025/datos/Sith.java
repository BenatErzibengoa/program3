package com.github.next.program3.preparacionParcial2025.program3.parcial2025.datos;


public class Sith extends Personaje implements UsuarioDeLaFuerza{
	private String poderOscuro;

	public Sith(String nombre, int vida, String poderOscuro) {
		super(nombre, vida);
		this.poderOscuro = poderOscuro;
	}

	public String getPoderOscuro() {
		return poderOscuro;
	}

	public void setPoderOscuro(String poderOscuro) {
		this.poderOscuro = poderOscuro;
	}

	@Override
	public String usarFuerza() {
		// TODO Auto-generated method stub
		return "El Sith usa la Fuerza para el lado oscuro";
	}
	
	

}
