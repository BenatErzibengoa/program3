package com.github.next.program3.swing.ejerciciosclase.dosventanas;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class VentanaPrincipal extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	
	
	private JLabel lblNombreVacio;
	private JLabel lblApellidoVacio;
	private JLabel lblDniVacio;
	private JLabel lblTelefonoVacio;
	
	
	public void setLblNombreVacio(String nombre) {
	    lblNombreVacio.setText(nombre);
	}

	public void setLblApellidoVacio(String apellido) {
	    lblApellidoVacio.setText(apellido);
;
	}

	public void setLblDniVacio(String dni) {
	    lblDniVacio.setText(dni);
	}

	public void setLblTelefonoVacio(String telefono) {
		lblTelefonoVacio.setText(telefono);
	}

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					VentanaPrincipal frame = new VentanaPrincipal();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public VentanaPrincipal() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Nombre");
		lblNewLabel.setBounds(96, 54, 48, 14);
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Apellido");
		lblNewLabel_1.setBounds(96, 90, 48, 14);
		contentPane.add(lblNewLabel_1);
		
		lblNombreVacio = new JLabel("");
		lblNombreVacio.setBounds(203, 54, 48, 14);
		contentPane.add(lblNombreVacio);
		
		lblApellidoVacio = new JLabel("");
		lblApellidoVacio.setBounds(203, 90, 48, 14);
		contentPane.add(lblApellidoVacio);
		
		JButton btnEditarDatos = new JButton("EditarDatos");
		btnEditarDatos.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				VentanaDatos miVentana = new VentanaDatos(VentanaPrincipal.this);
				miVentana.setVisible(true);
				VentanaPrincipal.this.setVisible(false);
			}
		});
		btnEditarDatos.setBounds(166, 197, 89, 23);
		contentPane.add(btnEditarDatos);
		
		JLabel lblDni = new JLabel("Dni");
		lblDni.setBounds(96, 123, 48, 14);
		contentPane.add(lblDni);
		
		JLabel lblTelefono = new JLabel("Telefono");
		lblTelefono.setBounds(96, 167, 48, 14);
		contentPane.add(lblTelefono);
		
		lblDniVacio = new JLabel("");
		lblDniVacio.setBounds(203, 115, 48, 14);
		contentPane.add(lblDniVacio);
		
		lblTelefonoVacio = new JLabel("");
		lblTelefonoVacio.setBounds(203, 167, 48, 14);
		contentPane.add(lblTelefonoVacio);
		
		

	}
}
