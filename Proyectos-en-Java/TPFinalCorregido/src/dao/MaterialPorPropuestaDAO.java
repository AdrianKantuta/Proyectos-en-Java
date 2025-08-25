package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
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
	public boolean guardarMateriaModificada(MaterialPorPropuesta matProp, String tituloAnterior) {
		int filasAfectadas = 0;
		Connection c = null;
		try {
			c = conectar();
			String sql = "UPDATE `democesi`.`materiales` SET `descripcion_material` = ?,`fuente_material` = ?,`enlace_material` = ?,`procedencia_material` = ?,`prioridad_material` = ?,`categoria_material` = ?,`titulo_material` = ? WHERE `materiales`.`titulo_material` = ?";					
			PreparedStatement pStmt = c.prepareStatement(sql);
			pStmt.setString(1, matProp.getDescripcion());
			pStmt.setString(2, matProp.getFuente());
			pStmt.setString(3, matProp.getEnlace());
			pStmt.setString(4, null);
			pStmt.setBoolean(5, false);
			pStmt.setInt(6, new CategoriaDAO().buscarCategoria(matProp.getDescripcionCategoria()));
			pStmt.setString(7, matProp.getTitulo());
			pStmt.setString(8, tituloAnterior);
			filasAfectadas = pStmt.executeUpdate();
			if (filasAfectadas > 0) {
				System.out.println(new SimpleDateFormat("yyyyMMdd_HHmmss").format(Calendar.getInstance().getTime()));
			}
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

	public boolean guardarMaterialInstitucional(MaterialPorPropuesta matProp) {
		int filasAfectadas = 0;
		Connection c = null;
		try {
			c = conectar();
			String sql = "INSERT INTO `democesi`.`materiales`(`descripcion_material`,`fuente_material`,`enlace_material`,`procedencia_material`,`prioridad_material`,`categoria_material`, `titulo_material`)VALUES(?,?,?,?,?,?,?)";
			PreparedStatement pStmt = c.prepareStatement(sql);
			pStmt.setString(1, matProp.getDescripcion());
			pStmt.setString(2, matProp.getFuente());
			pStmt.setString(3, matProp.getEnlace());
			pStmt.setString(4, null);
			pStmt.setBoolean(5, false);
			pStmt.setInt(6, new CategoriaDAO().buscarCategoria(matProp.getDescripcionCategoria()));
			pStmt.setString(7, matProp.getTitulo());
			filasAfectadas = pStmt.executeUpdate();
			if (filasAfectadas > 0) {
				System.out.println(new SimpleDateFormat("yyyyMMdd_HHmmss").format(Calendar.getInstance().getTime()));
			}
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
	
	
}
