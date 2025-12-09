package com.github.next.program3.preparacionParcial2025.program3.practicaOrdinaria.ui;

import javax.swing.*;

import com.github.next.program3.preparacionParcial2025.program3.practicaOrdinaria.domain.Usuario;

import java.awt.*;

public class LoginFrame extends JFrame {
    private JTextField txtUsuario;
    private JPasswordField txtContrasena;
    private JButton btnLogin;

    public LoginFrame(PrincipalFrame parent) {
        setTitle("Login FNAC");
        setSize(300, 160);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new GridLayout(3, 2, 5, 5));
        setLocationRelativeTo(null);

        add(new JLabel("Usuario:"));
        txtUsuario = new JTextField();
        add(txtUsuario);

        add(new JLabel("Contraseña:"));
        txtContrasena = new JPasswordField();
        add(txtContrasena);

        btnLogin = new JButton("Entrar");
        add(new JLabel(""));
        add(btnLogin);

        btnLogin.addActionListener(e -> {
            Usuario u = new Usuario(txtUsuario.getText(), new String(txtContrasena.getPassword()));
            if (comprobarContrasenya(u)) {
                parent.setLoggedIn(true);
                parent.setVisible(true);
                JOptionPane.showMessageDialog(this, "Inicio de sesión exitoso. Bienvenido, " + u.getUsuario());
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Usuario o contraseña incorrectos.");
            }
        });
    }

    private boolean comprobarContrasenya(Usuario u) {
        return u.getUsuario().equals("admin") && u.getContrasenya().equals("1234");
    }
}
