package com.github.next.program3.sql.tablasql;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Database {
	//SOLO VA A FUNCIONAR SI LO EJECUTAIS DESDE PROGRAM3, SI LO COPIAIS Y PEGAIS EN VUESTRO PROYECTO, PONED:
	// "jdbc:sqlite:usuarios.db"
	private static final String URL = "jdbc:sqlite:src/main/java/com/github/next/program3/sql/tablasql/usuarios.db";

    public static Connection connect() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    
    public static void createTable() {
        String sql = "CREATE TABLE IF NOT EXISTS usuarios (" +
                     "user TEXT PRIMARY KEY," +
                     "password TEXT NOT NULL)";
        try (Connection conn = connect();
             Statement stmt = conn.createStatement()) {
            stmt.executeUpdate(sql);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void insertUser(String user, String password) {
        String sql = "INSERT INTO usuarios(user, password) VALUES(?, ?)";
        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, user);
            pstmt.setString(2, password);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void deleteUser(String user) {
        String sql = "DELETE FROM usuarios WHERE user = ?";
        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, user);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static List<User> getUsers() {
    	try {
    		List<User> usuarios = new ArrayList<User>();
    		Connection conn = connect();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM usuarios");
            
            
            while(rs.next()) {
            	User user = new User(rs.getString("user"), rs.getString("password"));
            	usuarios.add(user);
            }
            
        	conn.close();
        	stmt.close();
        	rs.close();
        	return usuarios;
    	}catch(SQLException e) {
    		e.printStackTrace();
    		return null;
    	}

        

        
        
    }
}
