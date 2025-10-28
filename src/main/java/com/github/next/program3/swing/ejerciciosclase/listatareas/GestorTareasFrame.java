package com.github.next.program3.swing.ejerciciosclase.listatareas;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import com.github.next.program3.swing.ejerciciosclase.profesoralumno.Alumno;

import java.awt.BorderLayout;
import java.awt.Component;

import javax.swing.JLabel;
import javax.swing.SwingConstants;
import java.awt.Font;
import java.awt.FlowLayout;
import javax.swing.JTextField;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import java.awt.GridLayout;
import javax.swing.JScrollPane;
import javax.swing.JList;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.BoxLayout;

public class GestorTareasFrame extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textField;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					GestorTareasFrame frame = new GestorTareasFrame();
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
	public GestorTareasFrame() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 600, 400);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));
		
		JPanel panelNorte = new JPanel();
		contentPane.add(panelNorte, BorderLayout.NORTH);
		panelNorte.setLayout(new BorderLayout(0, 0));
		
		JLabel lblTitulo = new JLabel("GESTOR DE TAREAS DIARIAS");
		lblTitulo.setFont(new Font("Tahoma", Font.BOLD, 20));
		lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		panelNorte.add(lblTitulo, BorderLayout.NORTH);
		
		JPanel panelAñadir = new JPanel();
		panelNorte.add(panelAñadir, BorderLayout.SOUTH);
		panelAñadir.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 5));
		
		textField = new JTextField();
		panelAñadir.add(textField);
		textField.setColumns(15);
		
		JButton btnAñadir = new JButton("Añadir");
		panelAñadir.add(btnAñadir);
		
		JPanel panelCentro = new JPanel();
		contentPane.add(panelCentro, BorderLayout.CENTER);
		panelCentro.setLayout(new GridLayout(1, 2, 20, 10));
		
		
		JPanel panelIzq = new JPanel();
		panelCentro.add(panelIzq);
		panelIzq.setLayout(new BoxLayout(panelIzq, BoxLayout.Y_AXIS));
		
		JScrollPane scrollPaneIzq = new JScrollPane();
        DefaultListModel<String> modelPendientes = new DefaultListModel<>();
		JList listPendientes = new JList(modelPendientes);
		scrollPaneIzq.setViewportView(listPendientes);
		
		JLabel lblPendientes = new JLabel("Tareas pendientes");
		lblPendientes.setAlignmentX(Component.CENTER_ALIGNMENT); // Centrar en BoxLayout

		panelIzq.add(lblPendientes);
		panelIzq.add(scrollPaneIzq);

        
        
		JPanel panelDer = new JPanel();
		panelCentro.add(panelDer);
		panelDer.setLayout(new BoxLayout(panelDer, BoxLayout.Y_AXIS));
		
		JScrollPane scrollPaneDer = new JScrollPane();
        DefaultListModel<String> modelCompletadas = new DefaultListModel<>();
		JList listCompletadas = new JList(modelCompletadas);
		scrollPaneDer.setViewportView(listCompletadas);
		
		JLabel lblCompletadas = new JLabel("Tareas completadas");
		lblCompletadas.setAlignmentX(Component.CENTER_ALIGNMENT); // Centrar en BoxLayout
	
		panelDer.add(lblCompletadas);
		panelDer.add(scrollPaneDer);
		
		JPanel panelAbajo = new JPanel();
		contentPane.add(panelAbajo, BorderLayout.SOUTH);
		panelAbajo.setLayout(new BorderLayout(0, 0));
		
		JLabel lblTareasCompletadas = new JLabel("Tareas completadas: 0");
		panelAbajo.add(lblTareasCompletadas, BorderLayout.WEST);
		
		JPanel panel = new JPanel();
		panelAbajo.add(panel, BorderLayout.EAST);
		
		JButton btnCompletada = new JButton("Marcar como completada");
		panel.add(btnCompletada);
		
		JButton btnEliminar = new JButton("Eliminar tarea");
		panel.add(btnEliminar);
		
		JButton btnSalir = new JButton("Salir");
		panel.add(btnSalir);
		
		
		btnAñadir.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(!textField.getText().isEmpty() && !modelPendientes.contains(textField.getText())) {
					modelPendientes.addElement(textField.getText());
					textField.setText("");
				}
			}
		});
		
		btnCompletada.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String tarea = (String)listPendientes.getSelectedValue();
				if(tarea != null) {
					modelCompletadas.addElement(tarea);
					modelPendientes.removeElement(tarea);
					lblTareasCompletadas.setText("Tareas completadas: " + modelCompletadas.getSize());
				}
			}
		});
		
		btnEliminar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int index = listPendientes.getSelectedIndex();
				if(index != -1) {
					modelPendientes.remove(index);
				}
			}
		});
		
		btnSalir.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
			}
		});

	}

}
