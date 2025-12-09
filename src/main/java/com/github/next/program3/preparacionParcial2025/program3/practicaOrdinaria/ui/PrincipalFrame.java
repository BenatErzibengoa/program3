package com.github.next.program3.preparacionParcial2025.program3.practicaOrdinaria.ui;

import javax.swing.*;
import javax.swing.event.ListSelectionListener;

import com.github.next.program3.preparacionParcial2025.program3.practicaOrdinaria.domain.Libro;
import com.github.next.program3.preparacionParcial2025.program3.practicaOrdinaria.domain.Pelicula;
import com.github.next.program3.preparacionParcial2025.program3.practicaOrdinaria.domain.Producto;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class PrincipalFrame extends JFrame {
    private DefaultListModel<Producto> modelo;
    private boolean loggedIn = false; 
    private JList<Producto> lista;

    public PrincipalFrame() {
        setTitle("Inventario FNAC");
        setSize(700, 450); 
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setLayout(new BorderLayout());

        JLabel lblTitulo = new JLabel("Inventario FNAC", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 18));
        getContentPane().add(lblTitulo, BorderLayout.NORTH);

        JPanel panelCentral = new JPanel(new GridLayout(1, 2, 10, 0)); 
        
        // IZQUIERDA: LA LISTA
        modelo = new DefaultListModel<>();
        modelo.addAll(obtenerProductos());
        lista = new JList<>(modelo); 
        JScrollPane scrollLista = new JScrollPane(lista);
        
     // DERECHA: DETALLES CON JLABELS
        JPanel panelDetalles = new JPanel(new GridLayout(10, 1, 5, 5));
        panelDetalles.setBorder(BorderFactory.createTitledBorder("Detalles del producto"));

        // Creamos un JLabel para cada atributo
        JLabel lblTipo = new JLabel();
        JLabel lblNombre = new JLabel();
        JLabel lblPrecio = new JLabel();
        JLabel lblStock = new JLabel();
        JLabel lblTags = new JLabel();
        JLabel lblAutor = new JLabel();
        JLabel lblPaginas = new JLabel();
        JLabel lblDirector = new JLabel();
        JLabel lblGenero = new JLabel();

        // Añadimos todos al panel
        panelDetalles.add(lblTipo);
        panelDetalles.add(lblNombre);
        panelDetalles.add(lblPrecio);
        panelDetalles.add(lblStock);
        panelDetalles.add(lblTags);
        panelDetalles.add(lblAutor);
        panelDetalles.add(lblPaginas);
        panelDetalles.add(lblDirector);
        panelDetalles.add(lblGenero);
        
        panelCentral.add(scrollLista);
        panelCentral.add(new JScrollPane(panelDetalles));
        
        getContentPane().add(panelCentral, BorderLayout.CENTER);

        
        // BOTONES
        JPanel panelBotones = new JPanel();
        JButton btnVer = new JButton("Ver Detalles (Popup)");
        JButton btnAgregar = new JButton("Agregar Producto");
        JButton btnEditar = new JButton("Editar Producto"); 
        JButton btnEliminar = new JButton("Eliminar");
        
        panelBotones.add(btnVer);
        panelBotones.add(btnAgregar);
        panelBotones.add(btnEditar);
        panelBotones.add(btnEliminar);
        getContentPane().add(panelBotones, BorderLayout.SOUTH);
        
        lista.addListSelectionListener(e -> {
            Producto p = lista.getSelectedValue();
            if(p==null) {
            	return; //si p da null por cualquier motivo paramos
            }
            lblTipo.setText("Tipo: " + p.getClass().getSimpleName());
            lblNombre.setText("Nombre: " + p.getNombre());
            lblPrecio.setText("Precio: " + p.getPrecio() + " €");
            lblStock.setText("Stock: " + p.getStock());
            lblTags.setText("Tags: " + (p.getTags() != null ? String.join(", ", p.getTags()) : "-"));

            if (p instanceof Libro) {
                Libro l = (Libro) p;

                lblAutor.setText("Autor: " + l.getAutor());
                lblPaginas.setText("Páginas: " + l.getPaginas());
                //Desactivamos atributos Pelicula
                lblDirector.setText(""); 
                lblGenero.setText("");
            } else if (p instanceof Pelicula) {

                Pelicula pel = (Pelicula) p;
                lblDirector.setText("Director: " + pel.getDirector());
                lblGenero.setText("Género: " + pel.getGenero());
                //Desactivamos atributos Libro
                lblAutor.setText("");
                lblPaginas.setText("");
            }

        });

        // LÓGICA BOTONES 
        btnVer.addActionListener(e -> {
            if (!checkLogin()) return;
            Producto p = lista.getSelectedValue();
            if (p != null) {
                JOptionPane.showMessageDialog(this, p.getDescripcion());
            }
        });

        btnEliminar.addActionListener(e -> {
            if (!checkLogin()) return;
            int index = lista.getSelectedIndex();
            if (index != -1) {
                modelo.remove(index);
            }
        });

        // EDITAR PRODUCTO 
        btnEditar.addActionListener(e -> {
            if (!checkLogin()) return;
            Producto p = lista.getSelectedValue();
            if (p == null) {
                JOptionPane.showMessageDialog(this, "Selecciona un producto para editar");
                return;
            }
            // Ocultamos la ventana actual
            this.setVisible(false);
            // Abrimos la ventana correspondiente según el tipo
            if (p instanceof Libro) {
                new EditarLibroFrame(this, (Libro) p).setVisible(true);
            } else if (p instanceof Pelicula) {
                new EditarPeliculaFrame(this, (Pelicula) p).setVisible(true);
            }
        });
        
        btnAgregar.addActionListener(e -> {
            if (!checkLogin()) return;
            AñadirProductoFrame f = new AñadirProductoFrame(PrincipalFrame.this);
            f.setVisible(true);
            this.setVisible(false);
        });
    }
    
    public void añadirProducto(Producto producto) {
        if (producto != null) {
            modelo.addElement(producto); // Se añade al DefaultListModel y la JList se actualiza automáticamente
        }
    }


    private List<Producto> obtenerProductos() {
        List<Producto> lista = new ArrayList<>();
        lista.add(new Libro("El Hobbit", 19.99, 5, "J.R.R. Tolkien", 310));
        lista.add(new Pelicula("Inception", 14.99, 10, "Christopher Nolan", "Ciencia ficción"));
        lista.add(new Libro("1984", 12.50, 8, "George Orwell", 328));
        return lista;
    }
    
    private boolean checkLogin() {
    	if (!loggedIn) {
    		JOptionPane.showMessageDialog(this, "Debes iniciar sesión para realizar esta acción.");
    		this.setVisible(false);
    		new LoginFrame(this).setVisible(true);
    	return false;
    	}else {
        	return true;
    	}
    }
    
    public void setLoggedIn(boolean loggedIn) { this.loggedIn = loggedIn; }
}