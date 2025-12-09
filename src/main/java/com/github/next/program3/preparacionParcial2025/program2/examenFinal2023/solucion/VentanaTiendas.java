package com.github.next.program3.preparacionParcial2025.program2.examenFinal2023.solucion;

import java.awt.*;
import javax.swing.*;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import java.util.List;


public class VentanaTiendas extends JFrame {
    private JTextField tfNombre;
    private JComboBox<String> cbTipo;
    private JSpinner spArea;
    private JButton btnAdicionar, btnModificar, btnEliminar;
    private JList<Tienda> jListTiendas;
    private DefaultListModel<Tienda> listModel;

    private Database db;
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            VentanaTiendas v = new VentanaTiendas();
            v.setVisible(true);
        });
    }

    public VentanaTiendas() {
        setTitle("Tiendas");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        db = new Database();
        initComponents();
        loadTiendas();
    }

    private void initComponents() {
        JPanel campos = new JPanel(new GridLayout(3, 2, 8, 8));
        campos.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        campos.add(new JLabel("Nombre:"));
        tfNombre = new JTextField();
        campos.add(tfNombre);

        campos.add(new JLabel("Tipo de Tienda:"));
        cbTipo = new JComboBox<>(new String[]{"", "Moda", "Comida", "Tecnología", "Servicio", "Otros"});
        campos.add(cbTipo);

        campos.add(new JLabel("Área (m²):"));
        spArea = new JSpinner(new SpinnerNumberModel(0.0, 0.0, 10000.0, 0.5));
        campos.add(spArea);

        // Botones
        JPanel botones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        btnAdicionar = new JButton("Adicionar");
        btnModificar = new JButton("Modificar");
        btnEliminar = new JButton("Eliminar");
        botones.add(btnAdicionar);
        botones.add(btnModificar);
        botones.add(btnEliminar);

        // Lista
        listModel = new DefaultListModel<>();
        jListTiendas = new JList<>(listModel);
        jListTiendas.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scroll = new JScrollPane(jListTiendas);

        // Añadir listeners
        btnAdicionar.addActionListener(e -> {
            String nombre = tfNombre.getText().trim();
            String tipo = (String) cbTipo.getSelectedItem();
            double area = ((Number) spArea.getValue()).doubleValue();
            if (nombre.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Introduce un nombre.");
                return;
            }
            db.insertarTienda(nombre, tipo, area);
            loadTiendas();
            clearInputs();
        });

        btnModificar.addActionListener(e -> {
            String nombre = tfNombre.getText().trim();
            String tipo = (String) cbTipo.getSelectedItem();
            double area = ((Number) spArea.getValue()).doubleValue();
            if (nombre.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Introduce el nombre de la tienda a modificar.");
                return;
            }
            db.modificarTienda(nombre, tipo, area);
            loadTiendas();
            clearInputs();
        });

        btnEliminar.addActionListener(e -> {
            String nombre = tfNombre.getText().trim();
            if (nombre.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Introduce el nombre de la tienda a eliminar.");
                return;
            }
            db.eliminarTienda(nombre);
            loadTiendas();
            clearInputs();
        });

        // Cuando seleccionas en la JList, rellena campos
        jListTiendas.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                Tienda sel = jListTiendas.getSelectedValue();
                if (sel != null) {
                    tfNombre.setText(sel.getNombre());
                    cbTipo.setSelectedItem(sel.getTipo());
                    spArea.setValue(sel.getArea());
                }
            }
        });
        getContentPane().setLayout(new GridLayout(0, 1, 0, 0));

        // Layout principal: izquierda campos+botones, derecha lista
        JPanel Up = new JPanel(new BorderLayout());
        Up.add(campos, BorderLayout.NORTH);
        Up.add(botones, BorderLayout.SOUTH);
        getContentPane().add(Up);
        getContentPane().add(scroll);
    }

    private void loadTiendas() {
        listModel.clear();
        List<Tienda> tiendas = db.obtenerTiendas();
        for (Tienda t : tiendas) {
        	listModel.addElement(t);
        }
    }

    private void clearInputs() {
        tfNombre.setText("");
        cbTipo.setSelectedIndex(0);
        spArea.setValue(0.0);
        jListTiendas.clearSelection();
    }
}