package com.github.next.program3.swing.ejerciciosclase.profesoralumno;

import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class ProfesorFrame extends JFrame {
    private JList<Alumno> listaAlumnos;
    private JButton verDatosButton;
    private JPanel contentPane;


    public ProfesorFrame(Profesor profesor, ArrayList<Persona> personas) {
        setTitle("Panel del Profesor");
		setBounds(100, 100, 500, 400); //cambio esto
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        contentPane = new JPanel();
        contentPane.setLayout(null);
        setContentPane(contentPane);

        DefaultListModel<Alumno> model = new DefaultListModel<>();
        for (Persona p : personas) {
            if (p instanceof Alumno) {
                model.addElement((Alumno) p);
            }
        }
        
        //Crear JList y Scroll

        listaAlumnos = new JList<>(model);
        JScrollPane scrollpane = new JScrollPane(listaAlumnos);
		scrollpane.setBounds(20,20,300,200);
		contentPane.add(scrollpane);

        //Crear boton
        verDatosButton = new JButton("Ver datos del alumno");
        verDatosButton.setBounds(20, 240, 200, 30);
        verDatosButton.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		    	mostrarDatosAlumno();
		    }
		});
        
        contentPane.add(verDatosButton);
    }

    private void mostrarDatosAlumno() {
        Alumno seleccionado = listaAlumnos.getSelectedValue();
        if (seleccionado != null) {
        	JOptionPane.showMessageDialog(this,
                    "Nombre: " + seleccionado.getNombre() + "\n" +
                    "Usuario: " + seleccionado.getUsuario() + "\n" +
                    "DNI: " + seleccionado.getDni(),
                    "Datos del alumno", JOptionPane.INFORMATION_MESSAGE);
        }else {
            JOptionPane.showMessageDialog(this, "Selecciona un alumno");
        }
    }
}
