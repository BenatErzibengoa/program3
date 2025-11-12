package com.github.next.program3.preparacionParcial2025.program2.ExamenFinal2018.solucion.domain;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Aliado extends Personaje {
	private String equipamiento1;
	private String equipamiento2;

	public Aliado(String nombre, int vida) {
		super(nombre, vida);
	}

	public String getEquipamiento1() {
		return equipamiento1;
	}

	public void setEquipamiento1(String equipamiento1) {
		this.equipamiento1 = equipamiento1;
	}

	public String getEquipamiento2() {
		return equipamiento2;
	}

	public void setEquipamiento2(String equipamiento2) {
		this.equipamiento2 = equipamiento2;
	}


}
