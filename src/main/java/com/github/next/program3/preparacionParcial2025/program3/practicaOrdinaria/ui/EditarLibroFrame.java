package com.github.next.program3.preparacionParcial2025.program3.practicaOrdinaria.ui;

import javax.swing.*;
import java.awt.*;
import com.github.next.program3.preparacionParcial2025.program3.practicaOrdinaria.domain.Libro;

public class EditarLibroFrame extends JFrame {

    public EditarLibroFrame(PrincipalFrame parent, Libro libro) {
        setTitle("Editar Libro: " + libro.getNombre());
        setSize(400, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new GridLayout(9, 2, 10, 10));
        setResizable(false);

        JTextField txtNombre = new JTextField(libro.getNombre());
        JTextField txtPrecio = new JTextField(String.valueOf(libro.getPrecio()));
        JTextField txtStock = new JTextField(String.valueOf(libro.getStock()));
        JTextField txtAutor = new JTextField(libro.getAutor());
        JTextField txtPaginas = new JTextField(String.valueOf(libro.getPaginas()));

        // Tags
        String[] tags = libro.getTags();
        JTextField txtTag1 = new JTextField(tags.length > 0 ? tags[0] : "");
        JTextField txtTag2 = new JTextField(tags.length > 1 ? tags[1] : "");

        add(new JLabel("Nombre:")); add(txtNombre);
        add(new JLabel("Precio:")); add(txtPrecio);
        add(new JLabel("Stock:")); add(txtStock);
        add(new JLabel("Autor:")); add(txtAutor);
        add(new JLabel("Páginas:")); add(txtPaginas);
        add(new JLabel("Tag 1:")); add(txtTag1);
        add(new JLabel("Tag 2:")); add(txtTag2);

        JButton btnGuardar = new JButton("Guardar Cambios");
        JButton btnVolver = new JButton("Volver");
        add(new JLabel("")); add(btnGuardar);
        add(new JLabel("")); add(btnVolver);

        btnGuardar.addActionListener(e -> {
            try {
                libro.setNombre(txtNombre.getText());
                libro.setPrecio(Double.parseDouble(txtPrecio.getText()));
                libro.setStock(Integer.parseInt(txtStock.getText()));
                libro.setAutor(txtAutor.getText());
                libro.setPaginas(Integer.parseInt(txtPaginas.getText()));
                libro.setTags(new String[]{txtTag1.getText(), txtTag2.getText()});
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Error: revisa los valores numéricos.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            parent.setVisible(true);
            dispose();
        });

        btnVolver.addActionListener(e -> {
            parent.setVisible(true);
            dispose();
        });
    }
}
