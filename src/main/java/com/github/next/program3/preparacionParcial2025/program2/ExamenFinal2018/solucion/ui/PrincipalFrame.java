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
    private JLabel lblNombre, lblVida;
    private JButton btnVer;
    private JPanel panelCentro;

    public PrincipalFrame() {
        setTitle("Bienvenido");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        getContentPane().setLayout(new BorderLayout());

        JLabel lblTitulo = new JLabel("Bienvenido", SwingConstants.CENTER);
        getContentPane().add(lblTitulo, BorderLayout.NORTH);
        
        panelCentro = new JPanel();
        getContentPane().add(panelCentro, BorderLayout.CENTER);
        panelCentro.setLayout(new GridLayout(2, 1, 0, 30));
        

        DefaultListModel<Personaje> modelo = new DefaultListModel<>();
        modelo.addAll(obtenerPersonajes());
        JList<Personaje> listaPersonajes = new JList<>(modelo); 
        panelCentro.add(listaPersonajes, BorderLayout.CENTER);
        
        
        DefaultListModel<String> modeloPelicula = new DefaultListModel<>();
        JList<String> list = new JList(modeloPelicula);
        panelCentro.add(list);
        
        

        JPanel panelDerecha = new JPanel(new GridLayout(4, 1));
        panelDerecha.setPreferredSize(new Dimension(180, 0));
        getContentPane().add(panelDerecha, BorderLayout.EAST);

        btnVer = new JButton("Ver");
        lblNombre = new JLabel("");
        lblVida = new JLabel("");
        panelDerecha.add(btnVer);
        panelDerecha.add(lblNombre);
        panelDerecha.add(lblVida);
        getContentPane().add(panelDerecha, BorderLayout.EAST);


        btnVer.addActionListener(e -> {
            Personaje p = listaPersonajes.getSelectedValue();
            if (p instanceof Aliado) {
                EquipamientoFrame frame = new EquipamientoFrame((Aliado)p, this);
                frame.setVisible(true);
                this.setVisible(false);
            } else if (p instanceof Villano) {
            }
        });
        
        
        listaPersonajes.addListSelectionListener(e -> {
            Personaje p = listaPersonajes.getSelectedValue();
            if (p instanceof Villano) {
                lblNombre.setText("Nombre: " + p.getNombre());
                lblVida.setText("Vida: " + p.getVida());
                lblNombre.setVisible(true);
                lblVida.setVisible(true);
            } else {
                // Aliado seleccionado, ocultamos labels
                lblNombre.setVisible(false);
                lblVida.setVisible(false);
            }
        });
        
        listaPersonajes.addListSelectionListener(e -> {
            Personaje p = listaPersonajes.getSelectedValue();
            modeloPelicula.clear();
            modeloPelicula.addAll(p.obtenerPeliculas());
        });
    }


    private List<Personaje> obtenerPersonajes() {
        List<Personaje> lista = new ArrayList<>();
        Aliado aliado = new Aliado("robin", 100);
        aliado.añadirPelicula("Batman");
        
        Aliado aliado2 = new Aliado("batman", 100);
        aliado2.añadirPelicula("Batman");
        aliado2.añadirPelicula("Batman 2");
        aliado2.añadirPelicula("Batman 3");
        aliado2.añadirPelicula("Batman vs Superman");


        Villano villano = new Villano("joker", 80, "gas");
        villano.añadirPelicula("Batman");
        villano.añadirPelicula("Joker");
        villano.añadirPelicula("Joker2");


        lista.add(aliado);
        lista.add(aliado2);
        lista.add(villano);

        return lista;
    }

}