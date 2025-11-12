package com.github.next.program3.preparacionParcial2025.program2.ExamenFinal2018.solucion.ui;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import com.github.next.program3.preparacionParcial2025.program2.ExamenFinal2018.solucion.domain.Usuario;

import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {
    private JTextField txtUsuario;
    private JPasswordField txtContrasena;
    private JButton btnLogin;

    public LoginFrame() {
        setTitle("Login");
        setSize(300, 150);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridLayout(3, 2));

        add(new JLabel("Usuario:"));
        txtUsuario = new JTextField();
        add(txtUsuario);

        add(new JLabel("Contraseña:"));
        txtContrasena = new JPasswordField();
        add(txtContrasena);

        btnLogin = new JButton("Entrar");
        add(btnLogin);

        btnLogin.addActionListener(e -> {
            Usuario u = new Usuario(txtUsuario.getText(), new String(txtContrasena.getPassword()));
            if (comprobarContrasenya(u)) {
                new PrincipalFrame().setVisible(true);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Usuario o contraseña incorrectos.");
            }
        });
    }

    private boolean comprobarContrasenya(Usuario u) {
        return u.getUsuario().equals("batman") && u.getContrasenya().equals("batman");
    }
}