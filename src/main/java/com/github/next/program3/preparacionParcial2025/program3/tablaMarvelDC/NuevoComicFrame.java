package com.github.next.program3.preparacionParcial2025.program3.tablaMarvelDC;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class NuevoComicFrame extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField tituloField;
	private JTextField editorialField;
	private JTextField idField;



	/**
	 * Create the frame.
	 */
	public NuevoComicFrame(PrincipalFrame parent) {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		idField = new JTextField();
		idField.setBounds(135, 32, 96, 20);
		contentPane.add(idField);
		idField.setColumns(10);
		
		editorialField = new JTextField();
		editorialField.setBounds(135, 75, 96, 20);
		contentPane.add(editorialField);
		editorialField.setColumns(10);
		
		tituloField = new JTextField();
		tituloField.setBounds(135, 127, 96, 20);
		contentPane.add(tituloField);
		tituloField.setColumns(10);
		
		JButton btnNewButton = new JButton("Crear Comic");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				int id = Integer.parseInt(idField.getText());
				String editorial = editorialField.getText();
				String titulo = tituloField.getText();
				
				Comic c = new Comic(id, editorial, titulo);
				
				parent.añadirComic(c);
				
				parent.setVisible(true);
				parent.repaint();
				dispose();
				
			}
		});
		btnNewButton.setBounds(135, 186, 149, 23);
		contentPane.add(btnNewButton);

	}

}
