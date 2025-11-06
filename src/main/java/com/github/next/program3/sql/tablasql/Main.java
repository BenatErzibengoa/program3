package com.github.next.program3.sql.tablasql;

import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        Database.createTable();
        SwingUtilities.invokeLater(() -> new UserManagerFrame().setVisible(true));
    }
}
