package com.github.next.program3.preparacionParcial2025.program2.ExamenFinal2018.solucion.ui;


import javax.swing.*;

import com.github.next.program3.preparacionParcial2025.program2.ExamenFinal2018.solucion.domain.Aliado;
import com.github.next.program3.preparacionParcial2025.program2.ExamenFinal2018.solucion.domain.Personaje;
import com.github.next.program3.preparacionParcial2025.program2.ExamenFinal2018.solucion.domain.Villano;

import java.awt.*;
import java.io.*;
import java.util.*;

public class PrincipalFrame extends JFrame {

    private DefaultListModel<Personaje> modelo;

    public PrincipalFrame() {
    	//TODO
    }

    private void cargarPersonajes() {
        // Formato de archivo: tipo;nombre;vida;extra
        try (BufferedReader br = new BufferedReader(new FileReader("personajes.txt"))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] partes = linea.split(";");
                if (partes[0].equalsIgnoreCase("aliado")) {
                    modelo.addElement(new Aliado(partes[1], Integer.parseInt(partes[2])));
                } else {
                    modelo.addElement(new Villano(partes[1], Integer.parseInt(partes[2]), partes[3]));
                }
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error al leer personajes.txt");
        }
    }
}