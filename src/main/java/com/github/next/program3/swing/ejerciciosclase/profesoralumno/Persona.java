package com.github.next.program3.swing.ejerciciosclase.profesoralumno;

public abstract class Persona {
	private String usuario;
    private String contraseña;
	private String nombre;
    private String dni;

    public Persona(String usuario, String contraseña, String nombre, String dni) {
        this.usuario = usuario;
        this.contraseña = contraseña;
        this.nombre = nombre;
        this.dni = dni;
    }

    public String getUsuario() { return usuario; }
    public String getContraseña() { return contraseña; }
    public String getNombre() { return nombre; }
    public String getDni() { return dni; }
    
    @Override
	public String toString() {
		return "Persona [usuario=" + usuario + ", nombre=" + nombre + ", dni=" + dni + "]";
	}
}
