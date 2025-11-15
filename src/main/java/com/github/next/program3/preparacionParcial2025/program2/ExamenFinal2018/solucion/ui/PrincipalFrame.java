package com.github.next.program3.preparacionParcial2025.program2.ExamenFinal2018.solucion.ui;


import javax.swing.*;

import com.github.next.program3.preparacionParcial2025.program2.ExamenFinal2018.solucion.domain.Aliado;
import com.github.next.program3.preparacionParcial2025.program2.ExamenFinal2018.solucion.domain.Personaje;
import com.github.next.program3.preparacionParcial2025.program2.ExamenFinal2018.solucion.domain.Villano;

import java.awt.*;
import java.util.List;
import java.io.*;
import java.util.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class PrincipalFrame extends JFrame {
    private JLabel lblNombre, lblVida;
    private JButton btnVer;
    private JPanel panelCentro;
    private JPanel panelBotones;
    private JButton btnAñadirPersonaje;
    private JButton btnEliminarPersonaje;
    
    DefaultListModel<Personaje> modelo;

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
        

        modelo = new DefaultListModel<>();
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
        
        panelBotones = new JPanel();
        panelDerecha.add(panelBotones);
        
        btnAñadirPersonaje = new JButton("Añadir Personaje");
        panelBotones.add(btnAñadirPersonaje);
        
        btnEliminarPersonaje = new JButton("Eliminar Personaje");
        panelBotones.add(btnEliminarPersonaje);
        


        btnVer.addActionListener(e -> {
            Personaje p = listaPersonajes.getSelectedValue();
            if (p instanceof Aliado) {
                EquipamientoFrame frame = new EquipamientoFrame((Aliado)p, PrincipalFrame.this);
                frame.setVisible(true);
                this.setVisible(false);
            } 
        });
        
        btnAñadirPersonaje.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		NuevoPersonajeFrame frame = new NuevoPersonajeFrame(PrincipalFrame.this);
        		frame.setVisible(true);
        		setVisible(false);
        	}
        });
        
        btnEliminarPersonaje.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		//!!!! IMPORTANTE !!!!!
        		// Para que esto no de error, hay que modificar los listener del jlist
        		// y hacer una verificacion de que no devuelven null
        		// ya que al eliminar un personaje del modelo los listeners devuelven
        		// que el personaje seleccionado es null (cosa que solo pasa al eliminar un personaje)
        		int i = listaPersonajes.getSelectedIndex();
        		if(i != -1) {
        			modelo.remove(i);
        		}
        	}
        });
        
        
        listaPersonajes.addListSelectionListener(e -> {
            Personaje p = listaPersonajes.getSelectedValue();
            if (p == null)  
                return;
            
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
            if (p == null)  
                return;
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
    
    public void añadirPersonaje(Personaje personaje) {
    	modelo.addElement(personaje);
    }

}