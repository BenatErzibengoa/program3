package com.github.next.program3.sql.artistas;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ObtenerArtistas {
	
	public static void connect() {
		String url = "jdbc:sqlite:C:/Users/berci/Downloads/chinook.db";
		try {
			Connection conn = DriverManager.getConnection(url);	
			System.out.println("Conectado a sqlite");
			Statement stmnt = conn.createStatement();
			ResultSet rs = stmnt.executeQuery("Select * from artists");
			while(rs.next()) {
				String name = rs.getString("Name");
				Integer id = rs.getInt("ArtistId");
				System.out.println("Nombre : " + name + " ArtistId: " + id);
			}
		}catch(SQLException e) {
			e.printStackTrace();
		}		
	}
	
	public static void main(String[] args) {
		connect();
	}
}
