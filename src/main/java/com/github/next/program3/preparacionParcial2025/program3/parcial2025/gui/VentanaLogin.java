package com.github.next.program3.preparacionParcial2025.program3.parcial2025.gui;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

import com.github.next.program3.preparacionParcial2025.program3.parcial2025.datos.Jedi;
import com.github.next.program3.preparacionParcial2025.program3.parcial2025.datos.Usuario;


public class VentanaLogin extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JPasswordField password;
	private JTextField txtUsuario;
	private VentanaPrincipal parent;
	private Jedi p;
	



	/**
	 * Create the frame.
	 */
	public VentanaLogin(VentanaPrincipal parent,Jedi p) {
		this.parent=parent;
		this.p=p;
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));
		
		JPanel panel = new JPanel();
		contentPane.add(panel, BorderLayout.NORTH);
		
		JLabel lblLogin = new JLabel("LOGIN");
		panel.add(lblLogin);
		
		
		
		JPanel panel_1 = new JPanel();
		contentPane.add(panel_1, BorderLayout.CENTER);
		panel_1.setLayout(new GridLayout(2, 1, 0, 0));
		
		JPanel panel_3 = new JPanel();
		panel_1.add(panel_3);
		
		JLabel lblUsuario = new JLabel("Usuario: ");
		panel_3.add(lblUsuario);
		
		txtUsuario = new JTextField();
		panel_3.add(txtUsuario);
		txtUsuario.setColumns(10);
		
		JPanel panel_2 = new JPanel();
		panel_1.add(panel_2);
		
		JLabel lblPassword = new JLabel("Contraseña: ");
		panel_2.add(lblPassword);
		
		password = new JPasswordField();
		password.setPreferredSize(new Dimension(100, 20));
		panel_2.add(password);
		
		JButton btnEntrar = new JButton("ENTRAR");
		btnEntrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Usuario usuario = new Usuario(txtUsuario.getText(), String.copyValueOf(password.getPassword()));
				if(comprobarcontrasenya(usuario)) {
					//Pasamos el jedi seleccionado y la ventana principal 
					//para que VentanaEquipamiento muestre datos del jedi y 
					//pueda posteriormente volver a la ventana principal.
					VentanaEquipamiento nuevaVentana=new VentanaEquipamiento(p,parent);
					nuevaVentana.setVisible(true);
					VentanaLogin.this.setVisible(false);
					dispose();
				}else {
					JOptionPane.showMessageDialog(null, "Usuario o contrasena incorrecta.");
				}
			}
		});
		contentPane.add(btnEntrar, BorderLayout.SOUTH);
	
	}
	public boolean comprobarcontrasenya(Usuario u) {
		//MUY IMPORTANTE!!
		//El enunciado nos pide que el usuario debe ser el nombre del jedi seleccionado
		//y la contraseña el color del sable de luz del jedi.
		
		//Ojo! para tener acceso desde este metodo al jedi (p), es imprescindible que 
		//el jedi lo hayamos guardado en una variable global, si no, no tendremos acceso a dicha variable
		//y ojo de nuevo, porque si hacemos esto es imprescindible que en el constructor asignemos
		//a la variable jedi global el valor que recibimos por parametro(linea de codigo 41)
		
		String userInput = u.getUsuario();
		String passInput = u.getContrasena();
		
		if( userInput.equals(p.getNombre()) && passInput.equals(p.getSableLuz()) ) {
			return true;
		}return false;
		}
		
	
}