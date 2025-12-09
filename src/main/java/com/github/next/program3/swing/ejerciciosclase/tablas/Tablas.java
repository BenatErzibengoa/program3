package com.github.next.program3.swing.ejerciciosclase.tablas;

import java.awt.EventQueue;
import java.awt.Image;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.JTable;
import java.awt.BorderLayout;
import java.awt.Component;

public class Tablas extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Tablas frame = new Tablas();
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
	public Tablas() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));
		
		
		//1. paso --> definir nombre columnas
		String[] columnNames = {"Nombres", "Aprobado", "Materia", "Nota"};
		
		//2. paso --> crear modelo (donde guardamos los datos)
		//si ya tenemos los datos podemos introducirlos como parametro, pero como no los tenemos, ponemos null
		DefaultTableModel modelo = new DefaultTableModel(null, columnNames);
		
		//3. paso --> agregar datos al modelo
		Object[] fila1 = new Object[4]; // Creamos una fila. 4 columnas --> fila de 4 elementos
		fila1[0] = "Jose";
		fila1[1] = true;
		fila1[2] = "Prog";
		fila1[3] = 8;
		modelo.addRow(fila1); //Añadimos la fila al modelo
		
		//Se puede crear una fila mas rapidamente de esta forma:
		Object[] fila2 = {"Maria", false, "Math", 4};
		modelo.addRow(fila2);
		
		//Una vez hayamos recogido / creado los datos y los hayamos añadido al modelo,
		//Podemos crear una tabla y asignarle a la tabla el modelo
		JTable table = new JTable();
		table.setModel(modelo);
		//Esta linea lo hace WindowBuilder automaticamente, añade la tabla al panel principal
		contentPane.add(new JScrollPane(table));


		//Aqui le decimos a la tabla que al mostrarse en pantalla (renderizar) que la segunda columna se renderize distinto
		//Como? Si el valor que hay en la casilla es true --> iconPositivo; false --> iconNegativo
		
		//Añadimos un renderer a la primera columna
		table.getColumnModel().getColumn(1).setCellRenderer(new DefaultTableCellRenderer() {
			//**************************************************
			//******Esto se debe copiar y pegar siempre igual***
		    @Override
		    public Component getTableCellRendererComponent(JTable table, Object value,
		            boolean isSelected, boolean hasFocus, int row, int column) {

		        JLabel label = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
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
		        	label.setText(""); //ocultar 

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
