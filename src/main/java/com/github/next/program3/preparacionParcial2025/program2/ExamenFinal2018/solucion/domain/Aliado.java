package com.github.next.program3.preparacionParcial2025.program2.ExamenFinal2018.solucion.domain;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Aliado extends Personaje {
	private String[] equipo = new String[3];

	public Aliado(String nombre, int vida) {
		super(nombre, vida);
	}

	public String[] getEquipo() {
		return equipo;
	}

	public void setEquipo(String[] equipo) {
		this.equipo = equipo;
	}

	public void cargarEquipo() {
		try (BufferedReader br = new BufferedReader(new FileReader(getNombre() + ".txt"))) {
			for (int i = 0; i < 3; i++) {
				equipo[i] = br.readLine();
			}
		} catch (IOException e) {
			equipo = new String[] { "", "", "" };
		}
	}

	public void guardarEquipo() {
		try (BufferedWriter bw = new BufferedWriter(new FileWriter(getNombre() + ".txt"))) {
			for (String eq : equipo) {
				bw.write(eq + "\n");
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}
