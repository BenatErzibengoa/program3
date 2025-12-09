package com.github.next.program3.preparacionParcial2025.program3.practicaOrdinaria.ui;

import javax.swing.*;
import java.awt.*;
import com.github.next.program3.preparacionParcial2025.program3.practicaOrdinaria.domain.Pelicula;

public class EditarPeliculaFrame extends JFrame {

    public EditarPeliculaFrame(PrincipalFrame parent, Pelicula pelicula) {
        setTitle("Editar Película: " + pelicula.getNombre());
        setSize(400, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new GridLayout(9, 2, 10, 10));
        setResizable(false);

        JTextField txtNombre = new JTextField(pelicula.getNombre());
        JTextField txtPrecio = new JTextField(String.valueOf(pelicula.getPrecio()));
        JTextField txtStock = new JTextField(String.valueOf(pelicula.getStock()));
        JTextField txtDirector = new JTextField(pelicula.getDirector());
        JTextField txtGenero = new JTextField(pelicula.getGenero());

        // Tags
        String[] tags = pelicula.getTags();
        JTextField txtTag1 = new JTextField(tags.length > 0 ? tags[0] : "");
        JTextField txtTag2 = new JTextField(tags.length > 1 ? tags[1] : "");

        add(new JLabel("Nombre:")); add(txtNombre);
        add(new JLabel("Precio:")); add(txtPrecio);
        add(new JLabel("Stock:")); add(txtStock);
        add(new JLabel("Director:")); add(txtDirector);
        add(new JLabel("Género:")); add(txtGenero);
        add(new JLabel("Tag 1:")); add(txtTag1);
        add(new JLabel("Tag 2:")); add(txtTag2);

        JButton btnGuardar = new JButton("Guardar Cambios");
        JButton btnVolver = new JButton("Volver");
        add(new JLabel("")); add(btnGuardar);
        add(new JLabel("")); add(btnVolver);

        btnGuardar.addActionListener(e -> {
            try {
                pelicula.setNombre(txtNombre.getText());
                pelicula.setPrecio(Double.parseDouble(txtPrecio.getText()));
                pelicula.setStock(Integer.parseInt(txtStock.getText()));
                pelicula.setDirector(txtDirector.getText());
                pelicula.setGenero(txtGenero.getText());
                pelicula.setTags(new String[]{txtTag1.getText(), txtTag2.getText()});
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
