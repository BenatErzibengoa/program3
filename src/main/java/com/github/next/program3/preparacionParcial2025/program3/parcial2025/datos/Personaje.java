package com.github.next.program3.preparacionParcial2025.program3.parcial2025.datos;

public abstract class Personaje {
	private String nombre;
	private int vida;
	public Personaje(String nombre, int vida) {
		super();
		this.nombre = nombre;
		this.vida = vida;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public int getVida() {
		return vida;
	}
	public void setVida(int vida) {
		this.vida = vida;
	}
	@Override
	public String toString() {
		return "nombre=" + nombre;
	}
}
