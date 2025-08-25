package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import modelo.Categoria;

public class CategoriaDAO {
	private Connection conectar() {
		String url = "jdbc:mysql://localhost:3306/democesi";
		String usr = "root";
		String pass = "admin";
		Connection c = null;
		try {
			c = DriverManager.getConnection(url, usr, pass);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return c;
	}
	public ArrayList<Categoria> traerTodasLasCategoria() {
		ArrayList<Categoria> categorias = new ArrayList<>();
		Connection c = null;
		try {
			c = conectar();
			String sql = "SELECT `categorias`.`id_categoria`,`categorias`.`descripcion_categoria` FROM `democesi`.`categorias`";
			Statement stmt = c.createStatement();
			ResultSet rs = stmt.executeQuery(sql);
			while (rs.next()) {
				int id = rs.getInt("id_categoria");
				String descripcion = rs.getString("descripcion_categoria");
				Categoria cat = new Categoria(id, descripcion);
				categorias.add(cat);
			}
		} catch (SQLException ex) {
			ex.printStackTrace();
		} finally {
			try {
				if (c != null) {
					c.close();
				}
			} catch (SQLException ex) {
				ex.printStackTrace();
			}
		}
		return categorias;
	}

	public String buscarCategoria(int Ncategoria) {
		ArrayList<Categoria> categorias = traerTodasLasCategoria();
		String categoriaTipo = null;
		for (Categoria c : categorias) {
			if (c.getId() == Ncategoria) {
				categoriaTipo = c.getDescripcion();
			}
		}
		return categoriaTipo;
	}

	public int buscarCategoria(String categoria) {
		ArrayList<Categoria> categorias = traerTodasLasCategoria();
		int categoriaTipo = -1;
		for (Categoria c : categorias) {
			if (c.getDescripcion().equalsIgnoreCase(categoria) == true) {
				categoriaTipo = c.getId();
			}
		}
		return categoriaTipo;
	}
}
