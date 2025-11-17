package com.github.next.program3.preparacionParcial2025.program3.tablaMarvelDC;

import java.awt.Component;
import java.awt.EventQueue;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

import java.awt.GridLayout;
import java.awt.Image;

import javax.swing.JTable;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;


public class PrincipalFrame extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTable tablaPersonaje;
	private JTable tablaComic;
	private JButton btnNewButton;
	private JButton btnNewButton_1;
	List<Comic> comics;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					PrincipalFrame frame = new PrincipalFrame();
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
    public PrincipalFrame() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 600, 800);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        tablaComic = new JTable();

        JScrollPane scrollPane = new JScrollPane(tablaComic);
        scrollPane.setBounds(5, 5, 578, 410);
        contentPane.add(scrollPane);
        tablaComic.setRowHeight(30);

        tablaPersonaje = new JTable();
        JScrollPane scrollPane_1 = new JScrollPane(tablaPersonaje);
        scrollPane_1.setBounds(5, 465, 578, 410);
        contentPane.add(scrollPane_1);

        // Cargar datos simulados
        comics = simularLectura();
        
        cargarTablaComics();
        
        
        
        
        
        btnNewButton = new JButton("Añadir Comic");
        btnNewButton.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		NuevoComicFrame frame = new NuevoComicFrame(PrincipalFrame.this);
        		frame.setVisible(true);
        		setVisible(false);
        		        		
        	}
        });
        btnNewButton.setBounds(15, 426, 150, 23);
        contentPane.add(btnNewButton);
        
        btnNewButton_1 = new JButton("Eliminar Comic");
        btnNewButton_1.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		int fila = tablaComic.getSelectedRow();
                if (fila == -1) {
                    return;
                }
                // Eliminar de la lista
                comics.remove(fila);
                // Recargar tabla de cómics
                cargarTablaComics();
                // Limpiar tabla de personajes
                tablaPersonaje.setModel(new DefaultTableModel());
        	}
        });
        btnNewButton_1.setBounds(215, 426, 135, 23);
        contentPane.add(btnNewButton_1);


        // Listener: al seleccionar cómic, cargar personajes
        tablaComic.getSelectionModel().addListSelectionListener(e -> {
        	int fila = tablaComic.getSelectedRow();
        	if(fila != -1) {
                Comic seleccionado = comics.get(fila);
                cargarTablaPersonajes(seleccionado.getPersonajes());
        	}

        });
        
        
        
		tablaComic.getColumnModel().getColumn(1).setCellRenderer(new DefaultTableCellRenderer() {
			//**************************************************
			//******Esto se debe copiar y pegar siempre igual***
		    @Override
		    public Component getTableCellRendererComponent(JTable table, Object value,
		            boolean isSelected, boolean hasFocus, int row, int column) {

		        JLabel label = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
		   //*********************Hasta aqui**********************
		   //******************************************************
		        
		        //Creamos las imagenes y asignamos path
		        ImageIcon iconDC = new ImageIcon("C:/Users/berci/Downloads/dc.png");
		        ImageIcon iconMarvel = new ImageIcon("C:/Users/berci/Downloads/marvel.png");

		        //A la imagen le vamos a asginar la anchura que tiene la columna y la altura de la fila
	        	int cellWidth = table.getColumnModel().getColumn(column).getWidth();
	        	int cellHeight = table.getRowHeight(row);
		        
		        
		        //verificar si la casilla tiene un valor, y si ese valor es true cargamos iconPositivo
		        if (value != null &&  "DC".equals(value)) {
		        	//verificar si la imagen ha sido creada correctamente
		        	if(iconDC != null && iconDC.getIconWidth() > 0) {
		        		Image img = iconDC.getImage();
		        		//Retoques para reescalar la imagen (si la imagen no queda bien o no entra bien podemos redimensionar la imagen
		        		Image scaledImg = img.getScaledInstance(60, 60, Image.SCALE_SMOOTH);
		        		label.setIcon(new ImageIcon(scaledImg));
		        	}
		        	label.setText(""); //ocultar 

			        //verificar si la casilla tiene un valor, y si ese valor es false cargamos iconNegativo
		        } else if(value != null && "MARVEL".equals(value)) {
		            if(iconMarvel != null && iconMarvel.getIconWidth() > 0) {
		            	Image img = iconMarvel.getImage();
		            	Image scaledImg = img.getScaledInstance(60, 60, Image.SCALE_SMOOTH);
		            	label.setIcon(new ImageIcon(scaledImg));
		            }
		            label.setText("");
		        }
		        label.setHorizontalAlignment(JLabel.CENTER);
		        return label;
		    }
		});
    }

    
    public void añadirComic(Comic comic) {
    	 comics.add(comic);
    	 cargarTablaComics();
    	
    }
    
    private void cargarTablaComics() {
        String[] columnas = {"ID", "Editorial", "Título"};
        DefaultTableModel nuevoModelo = new DefaultTableModel(null, columnas);

        for (Comic comic : comics) {
            Object[] fila = { comic.getId(), comic.getEditorial(), comic.getTitulo() };
            nuevoModelo.addRow(fila);
        }

        tablaComic.setModel(nuevoModelo);

        // restaurar renderizado de imágenes
        tablaComic.getColumnModel().getColumn(1).setCellRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {

                JLabel label = (JLabel) super.getTableCellRendererComponent(
                    table, value, isSelected, hasFocus, row, column
                );

                ImageIcon iconDC = new ImageIcon("C:/Users/berci/Downloads/dc.png");
                ImageIcon iconMarvel = new ImageIcon("C:/Users/berci/Downloads/marvel.png");

                if ("DC".equals(value)) {
                    Image scaled = iconDC.getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH);
                    label.setIcon(new ImageIcon(scaled));
                    label.setText("");
                } else if ("MARVEL".equals(value)) {
                    Image scaled = iconMarvel.getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH);
                    label.setIcon(new ImageIcon(scaled));
                    label.setText("");
                }

                label.setHorizontalAlignment(JLabel.CENTER);
                return label;
            }
        });
    }




    private void cargarTablaPersonajes(List<Personaje> personajes) {
        String[] columnas = {"ID", "Nombre", "Email", "Editorial"};
        DefaultTableModel modeloPersonaje = new DefaultTableModel(null, columnas);
        for (Personaje p: personajes) {
            Object[] fila = {p.getId(), p.getNombre(), p.getEmail(), p.getEditorial()};
            modeloPersonaje.addRow(fila);
        }
        
        tablaPersonaje.setModel(modeloPersonaje);
        
        tablaPersonaje.setRowHeight(30);

        tablaPersonaje.getColumnModel().getColumn(3).setCellRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {

                JLabel label = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

                ImageIcon iconDC = new ImageIcon("C:/Users/berci/Downloads/dc.png");
                ImageIcon iconMarvel = new ImageIcon("C:/Users/berci/Downloads/marvel.png");

                if (value != null && "DC".equals(value)) {
                    Image img = iconDC.getImage();
                    Image scaled = img.getScaledInstance(60, 60, Image.SCALE_SMOOTH);
                    label.setIcon(new ImageIcon(scaled));
                    label.setText("");
                } 
                else if (value != null && "MARVEL".equals(value)) {
                    Image img = iconMarvel.getImage();
                    Image scaled = img.getScaledInstance(60, 60, Image.SCALE_SMOOTH);
                    label.setIcon(new ImageIcon(scaled));
                    label.setText("");
                }

                label.setHorizontalAlignment(JLabel.CENTER);
                return label;
            }
        });
    }
	
	
    private List<Comic> simularLectura() {
        List<Comic> comicsAux = new ArrayList<Comic>();
        Personaje diana = new Personaje(1, "Diana of Themiscyra", "wonder.woman@gmail.com", "DC");
        Personaje ororo = new Personaje(2, "Ororo Munroe", "storm@gmail.com", "MARVEL");
        Personaje linda = new Personaje(3, "Linda Lee Danvers", "supergirl@gmail.com", "DC");
        Personaje selina = new Personaje(4, "Selina Kyle", "catwoman@gmail.com", "DC");
        Personaje bruceBanner = new Personaje(5, "Bruce Banner", "hulk@gmail.com", "MARVEL");
        Personaje steveRogers = new Personaje(6, "Steve Rogers", "captain.america@gmail.com", "MARVEL");
        Personaje clarkKent = new Personaje(7, "Clark Kent", "superman@gmail.com", "DC");
        Personaje bruceWayne = new Personaje(8, "Bruce Wayne", "batman@gmail.com", "DC");
        Personaje peterParker = new Personaje(9, "Peter Parker", "spiderman@gmail.com", "MARVEL");
        Personaje jamesLogan = new Personaje(10, "James Logan", "wolverine@gmail.com", "MARVEL");
        Personaje superLopez = new Personaje(11, "Lopez", "lopez@gmail.com", "DC");

        
        
        Comic comic1 = new Comic(1, "DC", "Gods and Mortals");
        Comic comic2 = new Comic(2, "DC", "The New Frontier");
        Comic comic3 = new Comic(3, "DC", "Court of Owls");
        Comic comic4 = new Comic(4, "DC", "The Supergirl From Krypton");
        Comic comic5 = new Comic(5, "DC", "Batman & Catwoman 1");
        Comic comic6 = new Comic(6, "MARVEL", "X-Men Gold");
        Comic comic7 = new Comic(7, "MARVEL", "Civil War 1");
        Comic comic8 = new Comic(8, "MARVEL", "The Coming of the Hulk");
        Comic comic9 = new Comic(9, "MARVEL", "Amazing Fantasy");	        

        comic1.addPersonaje(diana);
        comic1.addPersonaje(superLopez);
        comic2.addPersonaje(diana);
        comic2.addPersonaje(bruceWayne);
        comic2.addPersonaje(clarkKent);
        comic3.addPersonaje(bruceWayne);
        comic4.addPersonaje(clarkKent);
        comic4.addPersonaje(linda);
        comic5.addPersonaje(selina);
        comic5.addPersonaje(bruceWayne);
        comic6.addPersonaje(jamesLogan);
        comic6.addPersonaje(ororo);
        comic7.addPersonaje(steveRogers);
        comic7.addPersonaje(peterParker);
        comic7.addPersonaje(jamesLogan);
        comic8.addPersonaje(bruceBanner);
        comic9.addPersonaje(peterParker);

        return new ArrayList<>(Arrays.asList(
                comic1, comic2, comic3, comic4, comic5,
                comic6, comic7, comic8, comic9
        ));     
}


}
