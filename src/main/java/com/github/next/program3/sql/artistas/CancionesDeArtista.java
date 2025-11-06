package com.github.next.program3.sql.artistas;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class CancionesDeArtista {

	public static void connect() {
		//!!! MUY IMPORTANTE, ESTE ES MI PATH PERO TU TENDRAS QUE INDICAR TU PATH !!!
		String url = "jdbc:sqlite:C:/Users/berci/Downloads/chinook.db";
		
			try {
				Connection conn = DriverManager.getConnection(url);
				Statement stmnt = conn.createStatement();				
				ResultSet rs = stmnt.executeQuery(
						"SELECT Name, Title, AlbumID "
					  + "FROM TRACKS "
					  + "JOIN ALBUMS on TRACKS.AlbumId=ALBUMS.AlbumID "
					  + "WHERE ALBUMS.ArtistId=1");

				while(rs.next()) {
					String title = rs.getString("Title");
					String albumName = rs.getString("Name");
					System.out.println("Album: " + title + " Name: " + albumName);
				}
				rs.close();
				stmnt.close();
				conn.close();
				
			} catch (SQLException e) {
				e.printStackTrace();
			}	
	
	}
	
	public static void main(String[] args) {
		connect();
	}
	
}
