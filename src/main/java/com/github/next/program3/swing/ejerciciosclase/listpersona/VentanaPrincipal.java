package com.github.next.program3.swing.ejerciciosclase.listpersona;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import com.github.next.program3.swing.ejerciciosclase.listpersona.VentanaDatos;

import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class VentanaPrincipal extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private DefaultListModel modelo;
	
	/*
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
*/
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
		setBounds(100, 100, 500, 400); //cambio esto
		setTitle("Lista de Personas"); //y esto
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		
		
		contentPane.setLayout(null);
		modelo = new DefaultListModel<>();
		JList list = new JList<>(modelo);
		JScrollPane scrollpane = new JScrollPane(list);
		scrollpane.setBounds(20,20,300,200);
		contentPane.add(scrollpane);
	
		JButton btnEliminar = new JButton("Eliminar");
		btnEliminar.setBounds(383, 129, 90, 26);
		btnEliminar.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        int index = list.getSelectedIndex();
		        if (index >= 0) {
		            modelo.remove(index);
		        } else {
		            JOptionPane.showMessageDialog(null, "Selecciona una persona para eliminar.");
		        }
		    }
		});
		contentPane.add(btnEliminar);

		JButton btnVisualizar = new JButton("Visualizar");
		btnVisualizar.setBounds(383, 177, 90, 26);
		btnVisualizar.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        Persona p = (Persona)list.getSelectedValue();
		        if (p != null) {
		            JOptionPane.showMessageDialog(null,
		               p.getNombre() + "\n" +
		               p.getApellido() + "\n" +
		               p.getDni() + "\n" + 
		               p.getDni());
		        } else {
		            JOptionPane.showMessageDialog(null, "Selecciona una persona para visualizar.");
		        }
		    }
		});
		contentPane.add(btnVisualizar);
		
		JButton btnAñadir = new JButton("Añadir");
		btnAñadir.setBounds(383, 91, 90, 26);
		btnAñadir.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				VentanaDatos miVentana = new VentanaDatos(VentanaPrincipal.this);
				miVentana.setVisible(true);
				VentanaPrincipal.this.setVisible(false);
			}
		});
		
		contentPane.add(btnAñadir);
		
	}
	
	public void añadirPersona(Persona p){
		modelo.addElement(p);
	}
}
