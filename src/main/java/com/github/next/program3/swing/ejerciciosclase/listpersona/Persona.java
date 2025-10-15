package com.github.next.program3.swing.ejerciciosclase.listpersona;

public class Persona {
    private String nombre;
    private String apellido;
    private String dni;
    private String telefono;


    public Persona(String nombre, String apellido, String dni, String telefono) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.dni = dni;
        this.telefono = telefono;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public String getDni() {
        return dni;
    }
    
    public String getTelefono() {
        return telefono;
    }

    @Override
    public String toString() {
        return "Persona [nombre=" + nombre + ", Dni=" + dni + ", Telefono=" + telefono + "]";
    }
}
