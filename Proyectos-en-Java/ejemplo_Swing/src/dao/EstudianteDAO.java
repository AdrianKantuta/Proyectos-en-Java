package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import modelo.Estudiante;

public class EstudianteDAO {
	public boolean guardar(Estudiante e) {
		String url = "jdbc:mysql://localhost:3306/mydb";
		String usr = "root";
		String pass = "admin";
		int filasAfectadas = 0;
		Connection c = null;
		try {
			c = DriverManager.getConnection(url, usr, pass);

			Statement stmt = c.createStatement();
			String sql = "INSERT INTO persona(nombre, edad) VALUES(?,?);";
			PreparedStatement pStmt = c.prepareStatement(sql);
			pStmt.setString(1, e.getNombre());
			pStmt.setInt(2, e.getDni());
			filasAfectadas = pStmt.executeUpdate();
		} catch (SQLException e1) {
			e1.printStackTrace();
		} finally {
			if (c != null)
				try {
					c.close();
				} catch (SQLException e1) {
					e1.printStackTrace();
				}
		}
		return filasAfectadas == 1;
	}

	public ArrayList<Estudiante> traerTodos() {
		ArrayList<Estudiante> estudiantes = new ArrayList<Estudiante>();
		String url = "jdbc:mysql://localhost:3306/ej1_51";
		String usr = "root";
		String pass = "admin";
		Connection c = null;
		try {
			c = DriverManager.getConnection(url, usr, pass);

			String sql = "INSERT INTO estudiantes(nombre, dni) VALUES(?,?);";
			Statement stmt = c.createStatement();

			ResultSet rs = stmt.executeQuery(sql);
		} catch (SQLException e1) {
			e1.printStackTrace();
		} finally {
			if (c != null)
				try {
					c.close();
				} catch (SQLException e1) {
					e1.printStackTrace();
				}
		}
		return estudiantes;
	}

	public void eliminar(Estudiante e) {
		String url = "jdbc:mysql://localhost:3306/ej1_51";
		String usr = "root";
		String pass = "admin";
		int filasAfectadas = 0;
		Connection c = null;
		try {
			c = DriverManager.getConnection(url, usr, pass);

			Statement stmt = c.createStatement();
			String sql = "";
			PreparedStatement pStmt = c.prepareStatement(sql);
			pStmt.setString(1, e.getNombre());
			pStmt.setInt(2, e.getDni());
			filasAfectadas = pStmt.executeUpdate();
		} catch (SQLException e1) {
			e1.printStackTrace();
		} finally {
			if (c != null)
				try {
					c.close();
				} catch (SQLException e1) {
					e1.printStackTrace();
				}
		}
	}
}
