package com.github.next.program3.swing.ejerciciosclase.listpersona;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.JLabel;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JTextField;

public class VentanaDatos extends JFrame {

	private static final long serialVersionUID = 1L;
	
	//JFrame parent;
	
	private JPanel contentPane;
	private JTextField textNombre;
	private JTextField textApellido;
	private JTextField textDni;
	private JTextField textTelefono;

	
	//NO HACE FALTA EL MAIN! ESTA VENTANA LA CORRE EL MAIN DE LA VENTANA PRINCIPAL
	/**
	 * Launch the application.
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					VentanaDatos frame = new VentanaDatos();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}
	 */

	
	
	
	/**
	 * Create the frame.
	 */
	public VentanaDatos(VentanaPrincipal parent) { //La variable parent muy importante, nos permite comunicarnos con la ventana principal		
		
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Nombre");
		lblNewLabel.setBounds(82, 54, 48, 14);
		contentPane.add(lblNewLabel);
		
		JLabel lblApellido = new JLabel("Apellido");
		lblApellido.setBounds(82, 93, 48, 14);
		contentPane.add(lblApellido);
		

		
		textNombre = new JTextField();
		textNombre.setBounds(156, 51, 96, 20);
		contentPane.add(textNombre);
		textNombre.setColumns(10);
		
		textApellido = new JTextField();
		textApellido.setColumns(10);
		textApellido.setBounds(156, 90, 96, 20);
		contentPane.add(textApellido);
		
		textDni = new JTextField();
		textDni.setColumns(10);
		textDni.setBounds(156, 131, 96, 20);
		contentPane.add(textDni);
		
		JLabel lblDni = new JLabel("DNI");
		lblDni.setBounds(82, 134, 48, 14);
		contentPane.add(lblDni);
		
		JLabel lblTelefono = new JLabel("Telefono");
		lblTelefono.setBounds(82, 171, 48, 14);
		contentPane.add(lblTelefono);
		
		textTelefono = new JTextField();
		textTelefono.setColumns(10);
		textTelefono.setBounds(156, 170, 96, 20);
		contentPane.add(textTelefono);
		
		JButton btnAceptar = new JButton("Aceptar");
        btnAceptar.setEnabled(false); // inicialmente deshabilitado

		btnAceptar.setBounds(110, 217, 89, 23);
		contentPane.add(btnAceptar);
		btnAceptar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String nombre = textNombre.getText();
				String apellido = textApellido.getText();
				String dni = textDni.getText();
				int telefonoNum = Integer.parseInt(textTelefono.getText());
				String telefonoStr = Integer.toString(telefonoNum); 	
				/*
				if(telefonoNum >= 600000000 && telefonoNum <= 699999999) {
					telefonoStr = Integer.toString(telefonoNum); 
					parent.setLblTelefonoVacio(telefonoStr);
				}else {
					parent.setLblTelefonoVacio("Numero de telefono incorrecto");
				}
				parent.setLblNombreVacio(nombre);
				parent.setLblApellidoVacio(apellido);
				parent.setLblDniVacio(dni);
				*/
				
				Persona p = new Persona(nombre, apellido, dni, telefonoStr);
				parent.añadirPersona(p);
				parent.setVisible(true);
				parent.repaint();
				dispose();
				
			}
		});
		

		
		JButton btnCancelar = new JButton("Cancelar");
		btnCancelar.setBounds(217, 217, 89, 23);
		contentPane.add(btnCancelar);
		btnCancelar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				parent.setVisible(true);
				parent.repaint();
				VentanaDatos.this.dispose();
			}
		});
		
		DocumentListener habilitarBotonListener = new DocumentListener() {
			
		    public void checkFields() {
		        boolean allFilled = //Trim elimina los espacios(asi si un textfield solo tiene espacios sigue sin ser valido para activar el boton)
		            !textNombre.getText().trim().isEmpty() && 
		            !textApellido.getText().trim().isEmpty() &&
		            !textDni.getText().trim().isEmpty() &&
		            !textTelefono.getText().trim().isEmpty();
		        btnAceptar.setEnabled(allFilled);
		    }

		    @Override
		    public void insertUpdate(DocumentEvent e) { checkFields(); }

		    @Override
		    public void removeUpdate(DocumentEvent e) { checkFields(); }

		    @Override
		    public void changedUpdate(DocumentEvent e) { checkFields(); }
		};

		textNombre.getDocument().addDocumentListener(habilitarBotonListener);
		textApellido.getDocument().addDocumentListener(habilitarBotonListener);
		textDni.getDocument().addDocumentListener(habilitarBotonListener);
		textTelefono.getDocument().addDocumentListener(habilitarBotonListener);
		

	    
	}
	

	

}
