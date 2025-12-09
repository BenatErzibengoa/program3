package com.github.next.program3.sql.tablasql;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class UserManagerFrame extends JFrame {
    private JTextField userField;
    private JTextField passField;
    private JList<User> userList;
    private DefaultListModel<User> listModel;

    public UserManagerFrame() {
        setTitle("Añadir usuarios");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Panel de entrada
        JPanel inputPanel = new JPanel(new GridLayout(3, 2));
        inputPanel.add(new JLabel("User:"));
        userField = new JTextField();
        inputPanel.add(userField);

        inputPanel.add(new JLabel("Password:"));
        passField = new JTextField();
        inputPanel.add(passField);

        JButton addButton = new JButton("Añadir usuario");
        JButton deleteButton = new JButton("Borrar usuario");
        inputPanel.add(addButton);
        inputPanel.add(deleteButton);

        // Lista de usuarios
        listModel = new DefaultListModel<>();
        userList = new JList<>(listModel);
        JScrollPane scrollPane = new JScrollPane(userList);

        add(inputPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        // Eventos
        addButton.addActionListener(e -> {
            String username = userField.getText();
            String pass = passField.getText();
            if (!username.isEmpty() && !pass.isEmpty()) {
                Database.insertUser(username, pass);
                refreshList();
                userField.setText("");
                passField.setText("");
            } 
        });

        deleteButton.addActionListener(e -> {
            String username = userField.getText();
            if (!username.isEmpty()) {
                Database.deleteUser(username);
                refreshList();
                userField.setText("");
            } 
        });

        //con esta linea de codigo al crear la ventana introducimos la informacion necesaria al modelo del JList
        refreshList();
    }
    
    
    //Con este metodo borramos lo que tengamos en el JList, cargamos los usuarios de la base de datos y los añadimos al JList
    private void refreshList() {
        listModel.clear();
        //!!! MUY IMPORTANTE!!!
        //Algunos me habeis comentado que .addAll os da error. Esto se debe a que este metodo se introdujo en java a partir 
        //de una version y que vuestra version es anterior a esa version. Si os pasa eso, reemplazad esa linea con las siguientes lineas:
        //List<User> usuarios = Database.getUsers();
        //for (User u: usuarios){
        //	listModel.addElement(u);
        //}
        listModel.addAll(Database.getUsers());
    }
}
