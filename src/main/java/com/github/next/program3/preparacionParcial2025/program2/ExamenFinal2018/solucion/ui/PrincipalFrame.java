package com.github.next.program3.preparacionParcial2025.program2.ExamenFinal2018.solucion.ui;


import javax.swing.*;

import com.github.next.program3.preparacionParcial2025.program2.ExamenFinal2018.solucion.domain.Aliado;
import com.github.next.program3.preparacionParcial2025.program2.ExamenFinal2018.solucion.domain.Personaje;
import com.github.next.program3.preparacionParcial2025.program2.ExamenFinal2018.solucion.domain.Villano;

import java.awt.*;
import java.util.List;
import java.io.*;
import java.util.*;

public class PrincipalFrame extends JFrame {

	public PrincipalFrame() {
		//TODO
	}

    private List<Personaje> leerPersonajesDesdeArchivo() {
        List<Personaje> lista = new ArrayList<>();
        String path = "C:/Users/berci/git/program3/src/main/java/com/github/next/program3/preparacionParcial2025/program2/ExamenFinal2018/solucion/personajes.txt";
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] partes = linea.split(";");
                if (partes[0].equalsIgnoreCase("aliado")) {
                    lista.add(new Aliado(partes[1], Integer.parseInt(partes[2])));
                } else if (partes[0].equalsIgnoreCase("villano")) {
                    lista.add(new Villano(partes[1], Integer.parseInt(partes[2]), partes[3]));
                }
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error al leer personajes.txt");
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
        return lista;
    }

}