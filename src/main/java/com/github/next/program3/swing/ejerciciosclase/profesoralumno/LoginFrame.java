package com.github.next.program3.swing.ejerciciosclase.profesoralumno;

import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.border.EmptyBorder;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class LoginFrame extends JFrame {
    private JTextField usuarioField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private ArrayList<Persona> personas;
	private JPanel contentPane;
	
	public static void main(String[] args) {
	    EventQueue.invokeLater(new Runnable() {
	        public void run() {
	            try {
	                ArrayList<Persona> personas = new ArrayList<>();
	                personas.add(new Alumno("juan", "1234", "Juan Pérez", "97383151Z"));
	                personas.add(new Alumno("ana", "abcd", "Ana López", "22634857P"));
	                personas.add(new Profesor("beñaterzi", "admin1234", "Beñat Erzibengoa", "72604897S"));

	                LoginFrame frame = new LoginFrame(personas);
	                frame.setVisible(true);
	            } catch (Exception e) {
	                e.printStackTrace();
	            }
	        }
	    });
	}


    public LoginFrame(ArrayList<Persona> personas) {
        this.personas = personas;
        setTitle("Login");
		setBounds(100, 100, 500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
		contentPane = new JPanel();
		contentPane.setLayout(null);
        setContentPane(contentPane);
        
		JLabel label = new JLabel("Usuario:");
		label.setBounds(93, 68, 100, 14);
		contentPane.add(label);
        usuarioField = new JTextField();
        usuarioField.setBounds(207, 65, 132, 20);
        contentPane.add(usuarioField);
        
        loginButton = new JButton("Login");
        loginButton.setBounds(151, 208, 126, 23);
        contentPane.add(loginButton);

        loginButton.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		    	login();
		    }
		});

        JLabel label_1 = new JLabel("Contraseña:");
        label_1.setBounds(93, 148, 100, 14);
        contentPane.add(label_1);
        passwordField = new JPasswordField();
        passwordField.setBounds(207, 145, 132, 20);
        contentPane.add(passwordField);
        JLabel label_2 = new JLabel();
        label_2.setBounds(324, 16, 0, 0);
        contentPane.add(label_2);
    }


    private void login() {
        String usuario = usuarioField.getText();
        String contraseña = new String(passwordField.getPassword());
        Persona encontrada = null;

        for (Persona p : personas) {
            if (p.getUsuario().equals(usuario) && p.getContraseña().equals(contraseña)) {
                encontrada = p;
                break;
            }
        }

        if (encontrada == null) {
            JOptionPane.showMessageDialog(this, "Usuario o contraseña incorrectos");
            return;
        }

        if (encontrada instanceof Alumno) {
            new AlumnoFrame((Alumno) encontrada).setVisible(true);
        } else if (encontrada instanceof Profesor) {
            new ProfesorFrame((Profesor) encontrada, personas).setVisible(true);
        }

        dispose();
    }


}
