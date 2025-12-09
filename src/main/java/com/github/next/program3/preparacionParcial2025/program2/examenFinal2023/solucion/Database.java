package com.github.next.program3.preparacionParcial2025.program2.examenFinal2023.solucion;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Database {
    private static final String URL = "jdbc:sqlite:examenTiendas.db";

    public Database() {
        try (Connection conn = DriverManager.getConnection(URL);
             Statement st = conn.createStatement()) {
            st.execute("CREATE TABLE IF NOT EXISTS tiendas (" +
                       "nombre TEXT PRIMARY KEY, " +
                       "tipo TEXT, " +
                       "area REAL)");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void insertarTienda(String nombre, String tipo, double area) {
        String sql = "INSERT INTO tiendas(nombre, tipo, area) VALUES(?, ?, ?)";
        try (Connection conn = DriverManager.getConnection(URL);
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nombre);
            ps.setString(2, tipo);
            ps.setDouble(3, area);
            ps.executeUpdate();
            System.out.println("Tienda añadida correctamente.");
        } catch (SQLException e) {
            System.out.println("Error al añadir tienda: " + e.getMessage());
        }
    }

    public void modificarTienda(String nombre, String tipo, double area) {
        String sql = "UPDATE tiendas SET tipo = ?, area = ? WHERE nombre = ?";
        try (Connection conn = DriverManager.getConnection(URL);
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, tipo);
            ps.setDouble(2, area);
            ps.setString(3, nombre);
            int filas = ps.executeUpdate();
            if (filas > 0)
                System.out.println("Tienda modificada correctamente.");
            else
                System.out.println("No existe una tienda con ese nombre.");
        } catch (SQLException e) {
            System.out.println("Error al modificar tienda: " + e.getMessage());
        }
    }

    public void eliminarTienda(String nombre) {
        String sql = "DELETE FROM tiendas WHERE nombre = ?";
        try (Connection conn = DriverManager.getConnection(URL);
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nombre);
            int filas = ps.executeUpdate();
            if (filas > 0)
                System.out.println("Tienda eliminada correctamente.");
            else
                System.out.println("No existe una tienda con ese nombre.");
        } catch (SQLException e) {
            System.out.println("Error al eliminar tienda: " + e.getMessage());
        }
    }
    
    public List<Tienda> obtenerTiendas() {
        List<Tienda> list = new ArrayList<>();
        String sql = "SELECT nombre, tipo, area FROM tiendas";
        try (Connection conn = DriverManager.getConnection(URL);
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                String nombre = rs.getString("nombre");
                String tipo = rs.getString("tipo");
                double area = rs.getDouble("area");
                list.add(new Tienda(nombre, tipo, area));
            }
        } catch (SQLException e) {
            System.out.println("Error al listar tiendas: " + e.getMessage());
        }
        return list;
    }
}

