package com.mbc.java;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class SqliteDB {
	//
	Connection connect = null;
	//
	Statement stmt = null;
	//constructor
	SqliteDB () {
		try {
			//
			Class.forName("org.sqlite.JDBC");
			//
			connect = DriverManager.getConnection("jdbc:sqlite::resource:database.db");
			System.out.println("Connected to database!");
			
		} catch (ClassNotFoundException e) {
			//
			System.out.println("JDBC class not found.");
			
		} catch (SQLException e) {
			//
			System.out.println("Cannot connecting to database");
		}
	}
	
	public void listBooks () {
		try {
			this.stmt = connect.createStatement();
			ResultSet result = stmt.executeQuery("SELECT * FROM books");
			
			result.next();
			
			while (result.next()) {
				
				int id = result.getInt(1);
				String author = result.getString(2);
				String title = result.getString(3);
				int year = result.getInt(4);
				String date = result.getString(5);
				
				System.out.println(id + " - " + author + " - " + title + " - " + year + " - " + date);
					
			}
		}catch (SQLException e) {

				e.printStackTrace();
			}
		} 
	//	
	public String getValue(int column, int row) {
		String value = "";
		try {		
			this.stmt = connect.createStatement();
			//
			ResultSet result = stmt.executeQuery("SELECT * FROM books");
			//
			for (int count = 1; count <= row; count++) {
				result.next();
			}
			//
			value = result.getString(column);					
		} catch (SQLException e) {
	
			e.printStackTrace();
		}
		//
		return value;
	}
	//
	public int countRows () {
		
		int numberOfRows = 0;
		try {
			this.stmt = connect.createStatement();
			//
			ResultSet results = stmt.executeQuery("SELECT COUNT(*) FROM books");
			//
			numberOfRows = results.getInt(1);
	
		}catch (SQLException e) {
			
			e.printStackTrace();
		}
		//
		return numberOfRows;
		
	}
	//
	public void addNewBook (String newAuthor,String newTitle, int newYear){
		//
		try {
			//
			this.stmt = connect.createStatement();
			//
			String statement = "INSERT INTO books(autor, title, year) VALUES('"
					+ newAuthor + "', '" + newTitle +  "', " + newYear +")";
			//		
			stmt.executeUpdate(statement);
					
		}catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public void removeBook(int id) {
		try {
			
			stmt.executeUpdate("DELETE FROM books WHERE id = " + id);
			
			this.stmt=connect.createStatement();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}
	
}
			
			
	

		
			
		
		
		
		
	

