package com.github.next.program3.swing.ejerciciosclase.tablas;

import java.awt.EventQueue;
import java.awt.Image;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

import com.github.next.program3.swing.ejerciciosclase.listpersona.Persona;

import javax.swing.JTable;
import java.awt.BorderLayout;
import java.awt.Component;

import javax.swing.JScrollPane;

public class TablaClase extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTable table;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					TablaClase frame = new TablaClase();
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
	public TablaClase() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));
		
		JScrollPane scrollPane = new JScrollPane();
		contentPane.add(scrollPane, BorderLayout.CENTER);
		
		table = new JTable();
		scrollPane.setViewportView(table);
		
		
		String[] columnNames = {"Nombre", "Aprobado", "Materia", "Nota"};
		
		DefaultTableModel modelo = new DefaultTableModel(null, columnNames);
		
		Object[] fila1 = new Object[4];
		fila1[0] = "Jose";
		fila1[1] = true; 
		fila1[2] = "Prog";
		fila1[3] = 7.5;
		modelo.addRow(fila1);
		
		Object[] fila2 = {"Ana", false, "Math", 3.7};
		modelo.addRow(fila2);
		
		
		table.setModel(modelo);
		
		
		
		table.getColumnModel().getColumn(1).setCellRenderer(new DefaultTableCellRenderer() {
			//**************************************************
			//******Esto se debe copiar y pegar siempre igual***
		    @Override
		    public Component getTableCellRendererComponent(JTable table, Object value,
		            boolean isSelected, boolean hasFocus, int row, int column) {

		        JLabel label = (JLabel) super.getTableCellRendererComponent
		        		(table, value, isSelected, hasFocus, row, column);
		      //*********************Hasta aqui**********************
			  //******************************************************
		        //Creamos las imagenes y asignamos path
		 
		        ImageIcon iconPositivo = new ImageIcon("C:/Users/berci/Downloads/check.png");
		        ImageIcon iconNegativo = new ImageIcon("C:/Users/berci/Downloads/close.png");
		        
		        //A la imagen le vamos a asginar la anchura que tiene la columna y la altura de la fila
	        	int cellWidth = table.getColumnModel().getColumn(column).getWidth();
	        	int cellHeight = table.getRowHeight(row);
		        
		        //verificar si la casilla tiene un valor, y si ese valor es true cargamos iconPositivo
		        if (value != null && (boolean) value == true) {
		        	
		        	//verificar si la imagen ha sido creada correctamente
		        	if(iconPositivo != null && iconPositivo.getIconWidth() > 0) {
		        		Image img = iconPositivo.getImage();
		        		//Retoques para reescalar la imagen (si la imagen no queda bien o no entra bien podemos redimensionar la imagen
		        		Image scaledImg = img.getScaledInstance(cellWidth - 80, cellHeight -2, Image.SCALE_SMOOTH);
		        		label.setIcon(new ImageIcon(scaledImg));
		        	}
		        	label.setText(""); //ocultamos el texto que habia en la casilla (true / false)

			        //verificar si la casilla tiene un valor, y si ese valor es false cargamos iconNegativo
		        } else if(value != null && (boolean) value == false) {
		            if(iconNegativo != null && iconNegativo.getIconWidth() > 0) {
		            	Image img = iconNegativo.getImage();
		            	Image scaledImg = img.getScaledInstance(cellWidth-90, cellHeight-2, Image.SCALE_SMOOTH);
		            	label.setIcon(new ImageIcon(scaledImg));
		            }
		            label.setText("");
		        }
		        label.setHorizontalAlignment(JLabel.CENTER);
		        return label;
		    }     
		});
	}
}
