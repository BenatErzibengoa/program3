package com.github.next.program3.preparacionParcial2025.program2.ExamenFinal2018.solucion.domain;

import java.util.ArrayList;
import java.util.List;

public class Personaje {
	private String nombre;
	private int vida;
	private List<String> peliculas = new ArrayList<String>();

	public Personaje(String nombre, int vida) {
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
		return nombre;
	}
	
	public void añadirPelicula(String pelicula) {
		peliculas.add(pelicula);
	}
	
	public List<String> obtenerPeliculas() {
		return peliculas;
	}
	
	
}
