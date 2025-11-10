package com.github.next.program3.preparacionParcial2025.program2.examenFinal2023.ejercicio5Plantilla;

import javax.swing.*;
import java.awt.*;
import java.util.List;


public class VentanaRestauranteReserva extends JFrame {
    private JButton botonConfirmar, botonCancelar, botonSimulacion;
    private JList<Reserva> listaPendientes, listaConfirmadas;
    private DefaultListModel<Reserva> modeloPendientes, modeloConfirmadas;

    public VentanaRestauranteReserva() {
        setTitle("Gestión de Reservas");
        setSize(650, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // Modelos de lista
        modeloPendientes = new DefaultListModel<>();
        modeloConfirmadas = new DefaultListModel<>();

        listaPendientes = new JList<>(modeloPendientes);
        listaConfirmadas = new JList<>(modeloConfirmadas);

        // Paneles con etiquetas y listas
        JPanel panelPendientes = new JPanel(new BorderLayout());
        JLabel labelPendientes = new JLabel("Reservas pendientes", SwingConstants.CENTER);
        labelPendientes.setFont(new Font("SansSerif", Font.BOLD, 14));
        panelPendientes.add(labelPendientes, BorderLayout.NORTH);
        panelPendientes.add(new JScrollPane(listaPendientes), BorderLayout.CENTER);

        JPanel panelConfirmadas = new JPanel(new BorderLayout());
        JLabel labelConfirmadas = new JLabel("Reservas confirmadas", SwingConstants.CENTER);
        labelConfirmadas.setFont(new Font("SansSerif", Font.BOLD, 14));
        panelConfirmadas.add(labelConfirmadas, BorderLayout.NORTH);
        panelConfirmadas.add(new JScrollPane(listaConfirmadas), BorderLayout.CENTER);

        // Panel central con ambas listas
        JPanel panelListas = new JPanel(new GridLayout(1, 2, 10, 0));
        panelListas.add(panelPendientes);
        panelListas.add(panelConfirmadas);

        // Panel inferior con botones
        JPanel panelBotones = new JPanel();
        botonConfirmar = new JButton("Confirmar");
        botonCancelar = new JButton("Cancelar");
        botonSimulacion = new JButton("Simulación");
        panelBotones.add(botonConfirmar);
        panelBotones.add(botonCancelar);
        panelBotones.add(botonSimulacion);

        add(panelListas, BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);

        cargarDatosIniciales();
        añadirListeners();
    }

    private void cargarDatosIniciales() {
        Restaurante r1 = new Restaurante("Barkaiztegi", 20);
        Restaurante r2 = new Restaurante("Arzak", 15);

        Reserva res1 = new Reserva("Ane", r1, 5);
        Reserva res2 = new Reserva("Jon", r2, 8);
        Reserva res3 = new Reserva("Mikel", r1, 10);

        DeustuZentroa.addReserva(res1);
        DeustuZentroa.addReserva(res2);
        DeustuZentroa.addReserva(res3);

        modeloPendientes.addElement(res1);
        modeloPendientes.addElement(res2);
        modeloPendientes.addElement(res3);
    }

    private void añadirListeners() {

        // 1. Confirmar reserva
        botonConfirmar.addActionListener(e -> {

        });

        // 2. Cancelar reserva
        botonCancelar.addActionListener(e -> {

        });

        // l. Simulación (cancelaciones automáticas)
        botonSimulacion.addActionListener(e -> {
           
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new VentanaRestauranteReserva().setVisible(true));
    }
}
