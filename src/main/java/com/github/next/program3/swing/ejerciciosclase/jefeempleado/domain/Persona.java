package com.github.next.program3.swing.ejerciciosclase.jefeempleado.domain;

public abstract class Persona {
    protected String usuario;
    protected String contraseña;
    protected String nombre;

    public Persona(String usuario, String contraseña, String nombre) {
        this.usuario = usuario;
        this.contraseña = contraseña;
        this.nombre = nombre;
    }

    public String getUsuario() {
        return usuario;
    }

    public String getContraseña() {
        return contraseña;
    }

    public String getNombre() {
    	try {
			Thread.sleep(100);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        return nombre;
    }

	@Override
	public String toString() {
		return "Persona [usuario=" + usuario + ", contraseña=" + contraseña + ", nombre=" + nombre + "]";
	}
}