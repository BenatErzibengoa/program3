package com.github.next.program3.swing.ejerciciosclase.jefeempleado.ui;

import javax.swing.*;

import com.github.next.program3.swing.ejerciciosclase.jefeempleado.db.Database;
import com.github.next.program3.swing.ejerciciosclase.jefeempleado.domain.Empleado;
import com.github.next.program3.swing.ejerciciosclase.jefeempleado.domain.Jefe;
import com.github.next.program3.swing.ejerciciosclase.jefeempleado.domain.Persona;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;


public class LoginFrame extends JFrame {
    private JTextField usuarioField;
    private JPasswordField passwordField;
	ArrayList<Persona> personas = new ArrayList<>();
	Database db;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Database db = new Database();
					LoginFrame frame = new LoginFrame(db);
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

    public LoginFrame(Database database) {
    	this.db = database;
    	db.dropTables();
    	db.inicializarBaseDatos();
    	
    	db.registrar(new Jefe("jefe1", "admin123", "Jefe General"));
    	db.registrar(new Empleado("ana", "1234", "Ana López"));
    	/*
        ana.añadirTarea("Preparar informe de ventas");
        ana.añadirTarea("Revisar inventario");
		*/
        db.registrar(new Empleado("juan", "abcd", "Juan Pérez"));
        /*
        juan.añadirTarea("Actualizar base de datos de clientes");
        juan.añadirTarea("Enviar correos de seguimiento");
		*/
        db.registrar(new Empleado("sofia", "pass", "Sofía Ramos"));
        /*
        sofia.añadirTarea("Organizar reunión semanal");
        sofia.añadirTarea("Diseñar presentación de resultados");
		*/
        
        
    	setTitle("Login Jefe - Empleado");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 300);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        setContentPane(panel);

        JLabel lblUsuario = new JLabel("Usuario:");
        lblUsuario.setBounds(60, 60, 80, 25);
        panel.add(lblUsuario);

        usuarioField = new JTextField();
        usuarioField.setBounds(150, 60, 150, 25);
        panel.add(usuarioField);

        JLabel lblContraseña = new JLabel("Contraseña:");
        lblContraseña.setBounds(60, 110, 80, 25);
        panel.add(lblContraseña);

        passwordField = new JPasswordField();
        passwordField.setBounds(150, 110, 150, 25);
        panel.add(passwordField);

        JButton btnLogin = new JButton("Iniciar sesión");
        btnLogin.setBounds(120, 180, 150, 30);
        panel.add(btnLogin);

        btnLogin.addActionListener(e -> login());
    }

    private void login() {
        String usuario = usuarioField.getText();
        String contraseña = new String(passwordField.getPassword());
        Persona encontrada = db.login(usuario, contraseña, "Jefe");
        if (encontrada == null) {
            JOptionPane.showMessageDialog(this, "Usuario o contraseña incorrectos");
            return;
        }
        System.out.println(encontrada.getNombre() +" se acaba de loguear: " +encontrada);
        if(encontrada instanceof Empleado) {
        	Empleado empleado = (Empleado) encontrada;
			List<String> tareas = empleado.getTareas();
			GestorTareasFrame frame = new GestorTareasFrame(empleado, false, tareas);
			frame.setVisible(true);
		}else if(encontrada instanceof Jefe) {
			 Random random = new Random();
			for(Persona p: db.getEmpleados()) {
				if(p instanceof Empleado) {
						Thread hilo = new Thread(() ->{
							Empleado empleado = (Empleado) p;
							List<String> tareas = empleado.getTareas();
							GestorTareasFrame frame = new GestorTareasFrame(empleado, false, tareas);
				            int x = random.nextInt(800); // rango horizontal
				            int y = random.nextInt(500); // rango vertical
				            frame.setLocation(x, y);
				            frame.setVisible(true);		
						});
						hilo.start();			
				}
			}
		}
        dispose();
    }

}
