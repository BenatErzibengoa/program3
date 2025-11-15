package com.github.next.program3.preparacionParcial2025.program2.ExamenFinal2018.solucion.ui;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.swing.*;

import com.github.next.program3.preparacionParcial2025.program2.ExamenFinal2018.solucion.domain.Aliado;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;


public class EquipamientoFrame extends JFrame {
    private JTextField[] txtEquipos = new JTextField[3];
    private Aliado aliado;
    private PrincipalFrame principal;
    private JTextField equip1Field;
    private JTextField equip2Field;

    public EquipamientoFrame(Aliado aliado, PrincipalFrame principal) {
        this.aliado = aliado;
        this.principal = principal;

        setTitle("Personaje: " + aliado.getNombre());
        setSize(300, 200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        getContentPane().setLayout(null);

        // Labels
        JLabel lblNewLabel = new JLabel("Equipamiento 1:");
        lblNewLabel.setBounds(10, 36, 89, 14);
        getContentPane().add(lblNewLabel);

        JLabel lblNewLabel_1 = new JLabel("Equipamiento 2:");
        lblNewLabel_1.setBounds(10, 61, 89, 14);
        getContentPane().add(lblNewLabel_1);

        // TextFields
        equip1Field = new JTextField();
        equip1Field.setBounds(109, 33, 96, 20);
        getContentPane().add(equip1Field);
        equip1Field.setColumns(10);

        equip2Field = new JTextField();
        equip2Field.setBounds(109, 58, 96, 20);
        getContentPane().add(equip2Field);
        equip2Field.setColumns(10);

        JButton btnVolver = new JButton("Volver");
        btnVolver.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		principal.setVisible(true);
        		repaint();
        		dispose();
        	}
        });
        btnVolver.setBounds(157, 120, 89, 23);
        getContentPane().add(btnVolver);
        
        JLabel lblNewLabel_2 = new JLabel("Soy "+ aliado.getNombre());
        lblNewLabel_2.setBounds(109, 11, 75, 14);
        getContentPane().add(lblNewLabel_2);

        // Cargar herramientas 
        equip1Field.setText(aliado.getEquipamiento1());
        equip2Field.setText(aliado.getEquipamiento2());
        
        JButton btnNewButton = new JButton("Guardar");
        btnNewButton.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		aliado.setEquipamiento1(equip1Field.getText());
        	    aliado.setEquipamiento2(equip2Field.getText());
        		principal.setVisible(true);
        		dispose();
        	}
        });
        btnNewButton.setBounds(51, 120, 89, 23);
        getContentPane().add(btnNewButton);

    }
}