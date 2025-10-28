package com.github.next.program3.swing.ejerciciosclase.curriculum;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import java.awt.BorderLayout;
import java.awt.Dimension;

import javax.swing.JLabel;
import javax.swing.JButton;
import java.awt.Panel;
import java.awt.GridLayout;
import java.awt.FlowLayout;
import javax.swing.JTextField;
import javax.swing.BoxLayout;
import javax.swing.DefaultListModel;
import javax.swing.JList;
import java.awt.Component;
import java.awt.ScrollPane;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JCheckBox;

public class CurriculumFrame extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField nombreField;
	private JTextField direccionField;
	private JTextField telefonoField;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					CurriculumFrame frame = new CurriculumFrame();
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
	public CurriculumFrame() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 500);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 10));
		
		JLabel lblNewLabel = new JLabel("POR FAVOR, RELLENA LOS DATOS DE TU CURRICULUM");
		lblNewLabel.setToolTipText("");
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);

		contentPane.add(lblNewLabel, BorderLayout.NORTH);
		
		JPanel panel_debajo = new JPanel();
		contentPane.add(panel_debajo, BorderLayout.SOUTH);
		
		JButton btnNewButton_1 = new JButton("Insertar Datos");
		panel_debajo.add(btnNewButton_1);
		
		JButton btnNewButton = new JButton("Salir");
		panel_debajo.add(btnNewButton);
		
		JPanel panel_centro = new JPanel();
		contentPane.add(panel_centro, BorderLayout.CENTER);
		panel_centro.setLayout(new GridLayout(0, 2, 15, 0));
		
		JPanel panelIzq = new JPanel();
		panelIzq.setBorder(new EmptyBorder(10, 10, 10, 10));
		panelIzq.setAlignmentX(Component.LEFT_ALIGNMENT);
		panelIzq.setAlignmentY(Component.TOP_ALIGNMENT);

		panel_centro.add(panelIzq);
		panelIzq.setLayout(new BoxLayout(panelIzq, BoxLayout.Y_AXIS));
		
		JPanel panel = new JPanel();
		panelIzq.add(panel);
		panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
		
		JLabel lblNombre = new JLabel("Nombre");
		panel.add(lblNombre);
		
		nombreField = new JTextField();
		panel.add(nombreField);
		nombreField.setMaximumSize(new Dimension(Integer.MAX_VALUE, nombreField.getPreferredSize().height));
		
		JLabel direccionLabel = new JLabel("Direccion");
		panel.add(direccionLabel);
		
		direccionField = new JTextField();
		direccionField.setMaximumSize(new Dimension(2147483647, 20));
		panel.add(direccionField);
		
		JLabel lblTelefono = new JLabel("Telefono");
		panel.add(lblTelefono);
		
		telefonoField = new JTextField();
		telefonoField.setMaximumSize(new Dimension(2147483647, 20));
		panel.add(telefonoField);

		
		
		JLabel lblNewLabel_4 = new JLabel("Otros datos de interes:");
		panelIzq.add(lblNewLabel_4);
		
		 String[] otrosDatos = {
		            "Soy tu consciencia"
		        };		JList list = new JList(otrosDatos);
		JScrollPane scrollPane = new JScrollPane(list);
		panelIzq.add(scrollPane);
	
		
		JPanel panelDer = new JPanel();
		panelDer.setAlignmentX(Component.LEFT_ALIGNMENT);
		panel_centro.add(panelDer);
		panelDer.setLayout(new GridLayout(2, 1, 0, 0));
		
		JPanel panelArr = new JPanel();
		panelDer.add(panelArr);
		panelArr.setLayout(new BoxLayout(panelArr, BoxLayout.Y_AXIS));
		
		JLabel estudiosLbl = new JLabel("Selecciona tus Estudios");
		panelArr.add(estudiosLbl);
		
		
		
		
		 String[] estudios = {
		            "Ingeniería Informática", "Ingeniería Industrial",
		            "Ingeniería Telecomunicaciones", "Arquitectura",
		            "Filología Vasca", "Derecho", "Psicología"
		        };
		 
		JList<String> listEstudios = new JList<>(estudios);
	    JScrollPane scrollEstudios = new JScrollPane(listEstudios);
		panelArr.add(scrollEstudios);
		
		JPanel panelAbj = new JPanel();
		panelDer.add(panelAbj);
		panelAbj.setLayout(new GridLayout(5, 5, 0, 0));

		JPanel panelBotonesSexo = new JPanel();

		panelBotonesSexo.setAlignmentX(Component.LEFT_ALIGNMENT);

		panelAbj.add(panelBotonesSexo);
		panelBotonesSexo.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));

		
		JRadioButton rdbtnNewRadioButton = new JRadioButton("Hombre");
		panelBotonesSexo.add(rdbtnNewRadioButton);
		
		JRadioButton rdbtnNewRadioButton_1 = new JRadioButton("Mujer");
		panelBotonesSexo.add(rdbtnNewRadioButton_1);
		
		JCheckBox viajarCheckBox = new JCheckBox("Disponibilidad para Viajar");
		panelAbj.add(viajarCheckBox);
		
		JCheckBox cocheCheckBox = new JCheckBox("Posee Coche Propio");
		panelAbj.add(cocheCheckBox);
		
		JCheckBox militarCheckBox = new JCheckBox("Exento Servicio Militar");
		panelAbj.add(militarCheckBox);



	}

}
