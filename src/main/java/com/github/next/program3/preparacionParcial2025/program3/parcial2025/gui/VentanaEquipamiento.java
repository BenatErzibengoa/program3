package com.github.next.program3.preparacionParcial2025.program3.parcial2025.gui;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

import com.github.next.program3.preparacionParcial2025.program3.parcial2025.datos.Jedi;


public class VentanaEquipamiento extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtEquip1;
	private JTextField txtEquip2;
	private JTextField txtEquip3;
	private Jedi j;
	private VentanaPrincipal p;


	/**
	 * Create the frame.
	 */
	public VentanaEquipamiento(Jedi j, VentanaPrincipal p) {
		this.j=j;
		this.p=p;
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblPersonaje = new JLabel("");
		lblPersonaje.setBounds(52, 53, 124, 13);
		contentPane.add(lblPersonaje);
		lblPersonaje.setText("Jedi: "+j.getNombre());
		
		txtEquip1 = new JTextField();
		txtEquip1.setBounds(127, 83, 96, 19);
		contentPane.add(txtEquip1);
		txtEquip1.setColumns(10);
		
		txtEquip2 = new JTextField();
		txtEquip2.setColumns(10);
		txtEquip2.setBounds(127, 125, 96, 19);
		contentPane.add(txtEquip2);
		
		txtEquip3 = new JTextField();
		txtEquip3.setColumns(10);
		txtEquip3.setBounds(127, 168, 96, 19);
		contentPane.add(txtEquip3);
		String[] equipamiento = j.getEquipo();
		txtEquip1.setText(equipamiento[0]);
		txtEquip2.setText(equipamiento[1]);
		txtEquip3.setText(equipamiento[2]);
		
		JButton btnGuardar = new JButton("GUARDAR");
		btnGuardar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String[] nuevoEquipamiento = {
			            txtEquip1.getText(),
			            txtEquip2.getText(),
			            txtEquip3.getText()
			        };
			        j.setEquipo(nuevoEquipamiento);
			        volver();
			}
		});
		btnGuardar.setBounds(284, 82, 96, 21);
		contentPane.add(btnGuardar);
		
		JButton btnVolver = new JButton("VOLVER");
		btnVolver.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				volver();
			}
		});
		btnVolver.setBounds(284, 140, 96, 21);
		contentPane.add(btnVolver);
	}
	private void volver() {
		VentanaEquipamiento.this.setVisible(false);
		p.setVisible(true);
		p.repaint(); //REPAINT!!!
	}
}

