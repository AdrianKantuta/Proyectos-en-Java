package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import modelo.MaterialPorPropuesta;

public class MaterialPorPropuestaDAO{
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
	public boolean guardarMateriaModificada(MaterialPorPropuesta Pro, String titulo) {
		int filasAfectadas = 0;
		Connection c = null;
		try {
			c = conectar();
			String sql = "UPDATE `democesi`.`materiales` SET `descripcion_material` = ?,`fuente_material` = ?,`enlace_material` = ?,`procedencia_material` = ?,`prioridad_material` = ?,`categoria_material` = ?,`titulo_material` = ? WHERE `materiales`.`titulo_material` = ?";					
			PreparedStatement pStmt = c.prepareStatement(sql);
			pStmt.setString(1, Pro.getDescripcion());
			pStmt.setString(2, Pro.getFuente());
			pStmt.setString(3, Pro.getEnlace());
			pStmt.setString(4, null);
			pStmt.setBoolean(5, false);
			pStmt.setInt(6, new CategoriaDAO().buscarCategoria(Pro.getDescripcionCategoria()));
			pStmt.setString(7, Pro.getTitulo());
			pStmt.setString(8, titulo);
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

	public boolean guardarMaterialInstitucional(MaterialPorPropuesta proMat) {
		int filasAfectadas = 0;
		Connection c = null;
		try {
			c = conectar();
			String sql = "INSERT INTO `democesi`.`materiales`(`descripcion_material`,`fuente_material`,`enlace_material`,`procedencia_material`,`prioridad_material`,`categoria_material`, `titulo_material`)VALUES(?,?,?,?,?,?,?)";
			PreparedStatement pStmt = c.prepareStatement(sql);
			pStmt.setString(1, proMat.getDescripcion());
			pStmt.setString(2, proMat.getFuente());
			pStmt.setString(3, proMat.getEnlace());
			pStmt.setString(4, null);
			pStmt.setBoolean(5, false);
			pStmt.setInt(6, new CategoriaDAO().buscarCategoria(proMat.getDescripcionCategoria()));
			pStmt.setString(7, proMat.getTitulo());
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
	public ArrayList<MaterialPorPropuesta> traerTodasLosMaterialesPropCompletos() {
		String columnaPrioridad = "prioridad_material";// Es un bool

		ArrayList<MaterialPorPropuesta> materiales = new ArrayList<MaterialPorPropuesta>();
		Connection c = null;
		try {
			c = conectar();
			String sql = "SELECT `materiales`.`id_material`,`materiales`.`descripcion_material`, `materiales`.`fuente_material`, "
					+ " `materiales`.`enlace_material`,  `materiales`.`procedencia_material`,  `materiales`.`prioridad_material`,"
					+ " `materiales`.`categoria_material`, `materiales`.`titulo_material`"
					+ " FROM `democesi`.`materiales`Where procedencia_material is null;";

			Statement stmt = c.createStatement();
			ResultSet rs = stmt.executeQuery(sql);
			while (rs.next()) {
				String titulo = rs.getString("titulo_material");
				int id = rs.getInt("id_material");
				String descripcion = rs.getString("descripcion_material");
				String fuente = rs.getString("fuente_material");
				String enlace = rs.getString("categoria_material");
				String descripcionCategoria = new CategoriaDAO().buscarCategoria(rs.getInt("categoria_material"));
				MaterialPorPropuesta matProp = new MaterialPorPropuesta(titulo, descripcion, fuente, enlace,
						 descripcionCategoria);
				materiales.add(matProp);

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
	

	
	
}
