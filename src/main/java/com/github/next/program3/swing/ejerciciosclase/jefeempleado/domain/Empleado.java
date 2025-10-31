package com.github.next.program3.swing.ejerciciosclase.jefeempleado.domain;

import java.util.ArrayList;
import java.util.List;

import javax.swing.DefaultListModel;

public class Empleado extends Persona{
	List<String> tareas = new ArrayList<String>();
	public Empleado(String username, String password, String nombre) {
		super(username, password, nombre);
	}
	
	public void añadirTarea(String tarea) {
		tareas.add(tarea);
	}
	
	public List<String> getTareas() {
		return tareas;
	}
	
}