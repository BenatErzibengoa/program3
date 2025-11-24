package com.github.next.program3.swing.ejerciciosclase.jefeempleado.db;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.github.next.program3.swing.ejerciciosclase.jefeempleado.domain.Empleado;
import com.github.next.program3.swing.ejerciciosclase.jefeempleado.domain.Jefe;
import com.github.next.program3.swing.ejerciciosclase.jefeempleado.domain.Persona;

public class Database {
    // Ajustar la URL a tu proyecto
    private  String URL = "jdbc:sqlite:src/main/java/com/github/next/program3/swing/ejerciciosclase/jefeempleado/db/usuarios.db"; 

    public  Connection connect() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    // crear Empleado o Jefe si no existen
    public void inicializarBaseDatos() {
        try {
        	Connection conn = connect();
            Statement stmt = conn.createStatement();
            
            // Tabla Empleado
            String sqlEmpleado = "CREATE TABLE IF NOT EXISTS Empleado (" +
                                 "username TEXT PRIMARY KEY," +
                                 "password TEXT NOT NULL,"+
                                 "name TEXT)";
            
            // Tabla Jefe
            String sqlJefe = "CREATE TABLE IF NOT EXISTS Jefe (" +
    		                "username TEXT PRIMARY KEY," +
    		                "password TEXT NOT NULL,"+
    		                "name TEXT)";

            
            stmt.executeUpdate(sqlEmpleado);
            stmt.executeUpdate(sqlJefe);
            stmt.close();
            conn.close();
            System.out.println("Tablas Empleado y Jefe inicializadas correctamente.");

        } catch (SQLException e) {
            System.err.println("Error al inicializar la base de datos: " + e.getMessage());
        }
        
    }
    

    public void registrar(Persona p) {
        String tabla;
        if (p instanceof Empleado) {
            tabla = "Empleado";
        } else if (p instanceof Jefe) {
            tabla = "Jefe";
        } else {
        	System.out.println("error");
        	return;
        }
        
        try {
        	Connection conn = connect();
        	
            String sql = "INSERT INTO " + tabla + " VALUES(?, ?, ?)";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            
            pstmt.setString(1, p.getUsuario()); 
            pstmt.setString(2, p.getContraseña()); 
            pstmt.setString(3, p.getNombre()); 

            pstmt.executeUpdate();
            System.out.println("Usuario " + p.getUsuario() + " registrado como " + tabla + ".");
            
            pstmt.close();
            conn.close();
            
        } catch (SQLException e) {
            System.out.println("Error al registrar usuario en la tabla " + tabla + ": " + e.getMessage());
        }
    }

  
    public Persona login(String username, String pass, String rol) {
        try  {
        	Connection conn = connect();
            String sql = "SELECT * FROM " + rol + " WHERE username = ? AND password = ?";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            
            pstmt.setString(1, username);
            pstmt.setString(2, pass);
            
            ResultSet rs = pstmt.executeQuery();
            Persona resultado = null;
            
            if (rs.next()) {
                String username_db = rs.getString("username");
                String password_db = rs.getString("password");
                String name_db = rs.getString("name");
                
                // Devuelve la instancia del tipo de usuario correcto
                if ("Empleado".equals(rol)) {
                    resultado = new Empleado(username_db, password_db, name_db); 
                } else { // "jefe"
                    // Asumiendo un constructor Jefe(username, password)
                    resultado = new Jefe(username_db, password_db, name_db); 
                }
            }
            rs.close(); 
            pstmt.close();
            conn.close();
            return resultado;
        } catch (SQLException e) {
            System.out.println("Error en el login para " + rol + ": " + e.getMessage());
            return null; 
        }  
    }
    
    public void dropTables() {
        String sqlEmpleado = "DROP TABLE IF EXISTS Empleado";
        String sqlJefe = "DROP TABLE IF EXISTS Jefe"; 
        try {
        	Connection conn = connect();
            Statement stmt = conn.createStatement();
            
            stmt.executeUpdate(sqlEmpleado);
            stmt.executeUpdate(sqlJefe);
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
    }   
    
    public List<Empleado> getEmpleados() {
        // La lista donde almacenaremos los objetos Empleado
        List<Empleado> empleados = new ArrayList<>();
        
        // Consulta SQL para seleccionar todos los campos de la tabla Empleado
        String sql = "SELECT username, password, name FROM Empleado"; 
        
        try (Connection conn = connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            // Iterar sobre el conjunto de resultados
            while (rs.next()) {
                // Extraer los datos de la fila actual
                String username = rs.getString("username");
                String password = rs.getString("password");
                String name = rs.getString("name");
                
                // Crear un nuevo objeto Empleado (asumiendo constructor(user, pass, name))
                Empleado empleado = new Empleado(username, password, name);
                
                // Añadirlo a la lista
                empleados.add(empleado);
            }
            
        } catch (SQLException e) {
            System.err.println("Error al obtener la lista de empleados: " + e.getMessage());
        }
        
        // Devolvemos la lista (vacía si hubo error o no hay resultados)
        return empleados;
    }
    
}