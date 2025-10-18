package com.github.next.program3.swing.ejerciciosclase.profesoralumno;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextArea;

public class AlumnoFrame extends JFrame {
	private JPanel contentPane;

    public AlumnoFrame(Alumno alumno) {
        setTitle("Panel del Alumno");
		setBounds(100, 100, 500, 400); //cambio esto
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
		contentPane = new JPanel();
        contentPane.setLayout(null);
        setContentPane(contentPane);


        JTextArea texto = new JTextArea();
        texto.setEditable(false);
        texto.setText("Nombre: " + alumno.getNombre() + "\n" +
                     "Usuario: " + alumno.getUsuario() + "\n" +
                     "Contraseña: " + alumno.getContraseña() + "\n" +
                     "DNI: " + alumno.getDni());
        texto.setBounds(10, 10, 480, 400);  // x=10, y=10, ancho=480, alto=400

        contentPane.add(texto);
    }
}