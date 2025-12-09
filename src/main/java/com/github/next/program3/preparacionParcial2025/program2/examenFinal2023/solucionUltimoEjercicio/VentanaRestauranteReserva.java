package com.github.next.program3.preparacionParcial2025.program2.examenFinal2023.solucionUltimoEjercicio;


import com.github.next.program3.preparacionParcial2025.program2.examenFinal2023.ejercicio5Plantilla.DeustuZentroa;
import com.github.next.program3.preparacionParcial2025.program2.examenFinal2023.ejercicio5Plantilla.Reserva;
import com.github.next.program3.preparacionParcial2025.program2.examenFinal2023.ejercicio5Plantilla.Restaurante;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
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

        // i. Confirmar reserva
        botonConfirmar.addActionListener(e -> {
            Reserva seleccionada = listaPendientes.getSelectedValue();
            if (seleccionada == null) {
                JOptionPane.showMessageDialog(this, "Selecciona una reserva pendiente.");
                return;
            }

            Restaurante restaurante = seleccionada.getRestaurante();
            int comensales = seleccionada.getComensales();

            if (restaurante.hayCapacidad(comensales)) {
                restaurante.ocupar(comensales);
                seleccionada.setEstado("confirmada");

                modeloPendientes.removeElement(seleccionada);
                modeloConfirmadas.addElement(seleccionada);

            } else {
                JOptionPane.showMessageDialog(this, "No hay capacidad suficiente en " + restaurante.getNombre());
            }
        });

        // k. Cancelar reserva
        botonCancelar.addActionListener(e -> {
            Reserva seleccionada = listaConfirmadas.getSelectedValue();
            if (seleccionada == null) {
                JOptionPane.showMessageDialog(this, "Selecciona una reserva confirmada para cancelar.");
                return;
            }

            seleccionada.getRestaurante().liberar(seleccionada.getComensales());
            DeustuZentroa.removeReserva(seleccionada);

            modeloConfirmadas.removeElement(seleccionada);
            JOptionPane.showMessageDialog(this, "Reserva cancelada y capacidad actualizada.");
        });

        // 3. Simulación (cancelaciones automáticas)
        botonSimulacion.addActionListener(e -> {
            Thread hilo = new Thread(() -> {
                List<Reserva> confirmadas = DeustuZentroa.getReservasConfirmadas();
                for (Reserva r : confirmadas) {
                    try {
                        System.out.println("Cancelando reserva de " + r.getRestaurante().getNombre()
                                + " (" + r.getComensales() + " comensales)");
                        r.getRestaurante().liberar(r.getComensales());
                        DeustuZentroa.removeReserva(r);
                        Thread.sleep(2000);
                    } catch (InterruptedException ex) {
                        ex.printStackTrace();
                    }
                }
                SwingUtilities.invokeLater(() -> modeloConfirmadas.clear());
            });
            hilo.start();
        });
        
        
        
        
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new VentanaRestauranteReserva().setVisible(true));
    }
}