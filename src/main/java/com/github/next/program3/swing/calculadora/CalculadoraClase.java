package com.github.next.program3.swing.calculadora;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import java.awt.BorderLayout;
import javax.swing.JLabel;
import javax.swing.JTextField;
import java.awt.Color;
import java.awt.GridLayout;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.util.List;
import java.awt.event.ActionEvent;

public class CalculadoraClase extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textField;
	private JPanel panel_1;

	
	// --- Lógica ---
	private double num1 = 0;
	private double num2 = 0;
	private double resultado = 0;
	private String operador = "";
	private boolean terminado = false;
	// ------------------------

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					CalculadoraClase frame = new CalculadoraClase();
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
	public CalculadoraClase() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));
		
		JPanel panel = new JPanel();
		contentPane.add(panel);
		panel.setLayout(new BorderLayout(0, 0));
		
		textField = new JTextField();
		textField.setBackground(new Color(141, 204, 235));
		textField.setEditable(false);
		panel.add(textField, BorderLayout.NORTH);
		textField.setColumns(10);
		
		panel_1 = new JPanel();
		panel.add(panel_1, BorderLayout.CENTER);
		panel_1.setLayout(new GridLayout(4, 4, 2, 2));
		
		
		String[] botones = {
                "7", "8", "9", "/",
                "4", "5", "6", "*",
                "1", "2", "3", "-",
                "0", ".", "=", "+"
        };

        for (String text : botones) {
            JButton button = new JButton(text);
            panel_1.add(button);
            button.addActionListener(new ControladorClase());
        }

	}
	
	 private class ControladorClase implements ActionListener {
	    @Override
	    public void actionPerformed(ActionEvent e) {
	    	if(terminado) {
	    		clear();
	    	}
	    	
	    	JButton botonSeleccionado = (JButton)e.getSource(); // obtener el boton que ha ejecutado el listener
	    	String valor = botonSeleccionado.getText();			// obtener el texto del boton
	    	String valorPantalla = textField.getText();			// obtener el texto escrito hasta el momento en pantalla

	    	
	    	
	    	if(esNumero(valor) || valor.equals(".")) {
	    		textField.setText(valorPantalla + valor);		//concatenar string("5", "6" --> "56" // "78", "." --> "78.")
	    	}else if(esOperador(valor)) {
	    		num1 = Double.parseDouble(valorPantalla);
	    		textField.setText("");
	    		operador = valor;
	    	}else if(valor.equals("=")) {
	    		num2 = Double.parseDouble(valorPantalla);
	    		switch(operador) {
	    		case "+":
	    			resultado = num1 + num2;
	    			break;
	    		case "-":
	    			resultado = num1 - num2;
	    			break;
	    		case "*":
	    			resultado = num1 * num2;
	    			break;
	    		case "/":
	    			resultado = num1 / num2;
	    			break;
	    		default:
	    			textField.setText("Error");
	    		}
	    		textField.setText(String.valueOf(resultado));
	    		terminado = true;
	    	}
	    	
	    }
	 }
	 
	 
	 private void clear() {
 		textField.setText("");
 		num1 = 0;
 		num2 = 0;
 		operador = "";
 		terminado = false;
	 }
	 
	 public static boolean esNumero(String comando) {
		 if (comando == null || comando.isEmpty()) { //verificamos por si acaso
			 return false; 
		 }
		 try { 
			 Integer.parseInt(comando); 
			 return true; //si no ha dado ningun error significa que es un numero 
		 } catch (NumberFormatException e) { 
			 return false; //si salta 'NumerFormatException' es que no es un numero } }
		 }
	 }
	 
	 
	 
	 private boolean esOperador(String valor) {
		 //Esta otra forma tambien es valida
		 //return valor.equals("+") || valor.equals("-") || valor.equals("*") || valor.equals("/");
		 List<String> operadores = List.of("+", "-", "*", "/");
		 return operadores.contains(valor);
	 }
	 
	 
	 
	 



}