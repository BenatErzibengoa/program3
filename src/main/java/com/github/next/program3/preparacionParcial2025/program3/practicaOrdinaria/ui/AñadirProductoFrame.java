package com.github.next.program3.preparacionParcial2025.program3.practicaOrdinaria.ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder; // Importante para los márgenes
import java.awt.*;
import com.github.next.program3.preparacionParcial2025.program3.practicaOrdinaria.domain.*;

public class AñadirProductoFrame extends JFrame {

    public AñadirProductoFrame(PrincipalFrame parent) {
        setTitle("Añadir Producto");
        setSize(450, 500); 
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setResizable(false);
        
        setLayout(new BorderLayout());

        JPanel pnlFormulario = new JPanel(new GridLayout(11, 2, 10, 10));
        pnlFormulario.setBorder(new EmptyBorder(20, 20, 20, 20));

        // Campos comunes
        JTextField txtNombre = new JTextField();
        JTextField txtPrecio = new JTextField();
        JTextField txtStock = new JTextField();

        // Campos específicos
        JTextField txtAutor = new JTextField();
        JTextField txtPaginas = new JTextField();
        JTextField txtDirector = new JTextField();
        JTextField txtGenero = new JTextField();

        // Tags
        JTextField txtTag1 = new JTextField();
        JTextField txtTag2 = new JTextField();

        // Combo
        JComboBox<String> comboTipo = new JComboBox<>(new String[]{"Libro", "Película"});

        pnlFormulario.add(new JLabel("Tipo de Producto:")); pnlFormulario.add(comboTipo);
        pnlFormulario.add(new JLabel("Nombre:")); pnlFormulario.add(txtNombre);
        pnlFormulario.add(new JLabel("Precio:")); pnlFormulario.add(txtPrecio);
        pnlFormulario.add(new JLabel("Stock:")); pnlFormulario.add(txtStock);
        pnlFormulario.add(new JLabel("Autor (Libro):")); pnlFormulario.add(txtAutor);
        pnlFormulario.add(new JLabel("Páginas (Libro):")); pnlFormulario.add(txtPaginas);
        pnlFormulario.add(new JLabel("Director (Película):")); pnlFormulario.add(txtDirector);
        pnlFormulario.add(new JLabel("Género (Película):")); pnlFormulario.add(txtGenero);
        pnlFormulario.add(new JLabel("Tag 1:")); pnlFormulario.add(txtTag1);
        pnlFormulario.add(new JLabel("Tag 2:")); pnlFormulario.add(txtTag2);
        pnlFormulario.add(new JLabel("")); pnlFormulario.add(new JLabel(""));
        JPanel pnlBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        JButton btnVolver = new JButton("Volver");
        JButton btnGuardar = new JButton("Guardar");
        pnlBotones.add(btnVolver);
        pnlBotones.add(btnGuardar);
        add(pnlFormulario, BorderLayout.CENTER);
        add(pnlBotones, BorderLayout.SOUTH);

        comboTipo.addActionListener(e -> {
            boolean esLibro = comboTipo.getSelectedItem().equals("Libro");
            txtAutor.setEnabled(esLibro);
            txtPaginas.setEnabled(esLibro);
            txtDirector.setEnabled(!esLibro);
            txtGenero.setEnabled(!esLibro);
        });
        comboTipo.setSelectedIndex(0); 
        txtDirector.setEnabled(false);
        txtGenero.setEnabled(false);

        // Guardar producto
        btnGuardar.addActionListener(e -> {
            try {
                String nombre = txtNombre.getText();
                double precio = Double.parseDouble(txtPrecio.getText());
                int stock = Integer.parseInt(txtStock.getText());
                String tag1 = txtTag1.getText();
                String tag2 = txtTag2.getText();

                Producto producto = null;

                if (comboTipo.getSelectedItem().equals("Libro")) {
                    String autor = txtAutor.getText();
                    int paginas = Integer.parseInt(txtPaginas.getText());
                    producto = new Libro(nombre, precio, stock, autor, paginas);
                } else { // Película
                    String director = txtDirector.getText();
                    String genero = txtGenero.getText();
                    producto = new Pelicula(nombre, precio, stock, director, genero);
                }

                producto.setTags(new String[]{tag1, tag2});
                parent.añadirProducto(producto);
                parent.setVisible(true);
                dispose();

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Error: revisa los valores numéricos.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnVolver.addActionListener(e -> {
            parent.setVisible(true);
            dispose();
        });
    }
}