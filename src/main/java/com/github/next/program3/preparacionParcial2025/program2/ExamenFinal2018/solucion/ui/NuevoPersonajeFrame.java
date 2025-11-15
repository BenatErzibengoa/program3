package com.github.next.program3.preparacionParcial2025.program2.ExamenFinal2018.solucion.ui;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import com.github.next.program3.preparacionParcial2025.program2.ExamenFinal2018.solucion.domain.Aliado;
import com.github.next.program3.preparacionParcial2025.program2.ExamenFinal2018.solucion.domain.Personaje;
import com.github.next.program3.preparacionParcial2025.program2.ExamenFinal2018.solucion.domain.Villano;

import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class NuevoPersonajeFrame extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField nombreField;
	private JTextField vidaField;


	/**
	 * Create the frame.
	 */
	public NuevoPersonajeFrame(PrincipalFrame parent) {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNombre = new JLabel("Nombre:");
		lblNombre.setBounds(107, 54, 48, 14);
		contentPane.add(lblNombre);
		
		JLabel lblVida = new JLabel("Vida:");
		lblVida.setBounds(107, 103, 48, 14);
		contentPane.add(lblVida);
		
		nombreField = new JTextField();
		nombreField.setBounds(175, 51, 96, 20);
		contentPane.add(nombreField);
		nombreField.setColumns(10);
		
		vidaField = new JTextField();
		vidaField.setBounds(175, 100, 96, 20);
		contentPane.add(vidaField);
		vidaField.setColumns(10);
		
		JButton btnNewButton = new JButton("Crear Personaje");
		btnNewButton.setBounds(158, 197, 130, 23);
		contentPane.add(btnNewButton);
		
		JComboBox combobox = new JComboBox();
		combobox.setModel(new DefaultComboBoxModel(new String[] {"Aliado", "Villano"}));
		combobox.setBounds(175, 146, 96, 22);
		contentPane.add(combobox);
		
		JLabel lblNewLabel = new JLabel("Equipo:");
		lblNewLabel.setBounds(107, 150, 48, 14);
		contentPane.add(lblNewLabel);

		
		
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String nombre = nombreField.getText();
				String vida_texto = vidaField.getText();
				String equipo = (String) combobox.getSelectedItem();
				Personaje personaje = null;
				
				if(!nombre.equals("") && !vida_texto.equals("") && equipo != null) {
					int vida = Integer.parseInt(vida_texto);
					if(equipo.equals("Aliado")) {
						personaje = new Aliado(nombre, vida);
					}else if(equipo.equals("Villano")) {
						personaje = new Villano(nombre, vida, "");
					}
					else {
						JOptionPane.showMessageDialog(null, "Error");
						return; //asi paramos de ejecutar el listener
					}
					//Añadimos nuevo personaje al frame principal
					parent.añadirPersonaje(personaje);
				}
				//Activamos la ventana principal
				parent.setVisible(true);
				parent.repaint();
				
				//Eliminamos NuevoPersonajeFrame
				dispose();
				
			}
		});
	}
}
