package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import modelo.Material;
import modelo.MaterialInstitucional;
import modelo.MaterialPorPropuesta;

public class MaterialDAO {
	private Connection conectar() {
		String url = "jdbc:mysql://localhost:3306/democesi";
		String usr = "root";
		String pass = "admin";
		Connection c = null;
		try {
			c = DriverManager.getConnection(url, usr, pass);
		} catch (SQLException ex) {
			// TODO Auto-generated catch block
			ex.printStackTrace();
		}
		return c;

	}
	public boolean eliminarMaterial(String titulo) {

		int filasAfectadas = 0;
		Connection c = null;
		try {
			c = conectar();
			String sql = "DELETE FROM `democesi`.`materiales` WHERE titulo_material = ?;";
			PreparedStatement pStmt = c.prepareStatement(sql);
			pStmt.setString(1, titulo);
			filasAfectadas = pStmt.executeUpdate();
		} catch (SQLException ex) {
			// TODO Auto-generated catch block
			ex.printStackTrace();
		} finally {
			try {
				if (c != null) {
					c.close();
				}
			} catch (SQLException ex) {
				// TODO Auto-generated catch block
				ex.printStackTrace();
			}
		}
		return filasAfectadas != 0;

	}
	public ArrayList<Material> traerTodasLosMateriales() {
		ArrayList<Material> materiales = new ArrayList<Material>();
		Connection c = null;
		try {
			c = conectar();
			String sql = "SELECT `materiales`.`id_material`,`materiales`.`descripcion_material`, `materiales`.`fuente_material`,  `materiales`.`enlace_material`,  `materiales`.`procedencia_material`,  `materiales`.`prioridad_material`, `materiales`.`categoria_material`, `materiales`.`titulo_material` FROM `democesi`.`materiales`;";
			Statement stmt = c.createStatement();
			
			ResultSet rs = stmt.executeQuery(sql);
			while (rs.next()) {
				String titulo = rs.getString("titulo_material");
				String descripcion = rs.getString("descripcion_material");
				String fuente = rs.getString("fuente_material");
				String procedencia = rs.getString("procedencia_material");
				String descripcionCategoria =new CategoriaDAO().buscarCategoria(rs.getInt("categoria_material"));
				boolean prioridad = rs.getBoolean("prioridad_material");
				String enlace = rs.getString("enlace_material");
				if(procedencia==null) {
					MaterialPorPropuesta matProp = new MaterialPorPropuesta(titulo, descripcion, fuente, enlace,
							 descripcionCategoria);
					materiales.add(matProp);
				}
				else {
				MaterialInstitucional matInst = new MaterialInstitucional(descripcion, fuente, enlace, procedencia, prioridad,  descripcionCategoria,  titulo);
				materiales.add(matInst);
				}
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
		return materiales;
		
	}

	public ArrayList<Material> traerTodasLosMaterialesIdYTitulo() {
		ArrayList<Material> materiales = new ArrayList<Material>();
		Connection c = null;
		try {
			c = conectar();
			String sql = "SELECT `materiales`.`id_material`, `materiales`.`titulo_material`, `materiales`.`procedencia_material` FROM `democesi`.`materiales`;";
			Statement stmt = c.createStatement();
			ResultSet rs = stmt.executeQuery(sql);
			while (rs.next()) {
				String titulo = rs.getString("titulo_material");
				int id = rs.getInt("id_material");
				String procedencia = rs.getNString("procedencia_material");
				if(procedencia==null) {
					MaterialPorPropuesta matProp = new MaterialPorPropuesta(titulo);
					materiales.add(matProp);
				}
				else {
				MaterialInstitucional matInst = new MaterialInstitucional(titulo);
				materiales.add(matInst);
				}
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
		return materiales;
		
	}
	public int traerIDMaterialPorTitulo(Material m) {
		int id = -1;
		Connection c = null;
		try {
			c = conectar();
			String sql = "SELECT `materiales`.`id_material` FROM `democesi`.`materiales` where titulo_material = ?";
			PreparedStatement pStmt = c.prepareStatement(sql);
			pStmt.setString(1, m.getTitulo());
			ResultSet rs = pStmt.executeQuery();
			if (rs.next()) {
				id = rs.getInt("id_material");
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
		return id;
	}

	public int buscarIdDeMaterial(Material mt) {
		return traerIDMaterialPorTitulo(mt);
	}
	

}
