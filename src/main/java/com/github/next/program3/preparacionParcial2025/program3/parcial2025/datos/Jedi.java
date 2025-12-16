package com.github.next.program3.preparacionParcial2025.program3.parcial2025.datos;


public class Jedi extends Personaje implements UsuarioDeLaFuerza{
	private String sableLuz;
	private String[]equipo=new String[3];
	public Jedi(String nombre, int vida, String sableLuz) {
		super(nombre, vida);
		this.sableLuz = sableLuz;
	}

	
	public String getSableLuz() {
		return sableLuz;
	}
	public void setSableLuz(String sableLuz) {
		this.sableLuz = sableLuz;
	}
	public String[] getEquipo() {
		return equipo;
	}
	public void setEquipo(String[] equipo) {
		this.equipo = equipo;
	}


	@Override
	public String usarFuerza() {
		return "El Jedi usa la Fuerza para el bien.";
	}

	
	

}
