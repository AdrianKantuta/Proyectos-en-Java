package dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;

import modelo.MaterialInstitucional;

public class MaterialInstitucionalDAO {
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
	
	public boolean guardarMaterialInstitucionalModificado(MaterialInstitucional matInst, String tituloAnterior) {
		int filasAfectadas = 0;
		Connection c = null;
		try {
			c = conectar();
			String sql = "UPDATE `democesi`.`materiales` SET `descripcion_material` = ?,`fuente_material` = ?,`enlace_material` = ?,`procedencia_material` = ?,`prioridad_material` = ?,`categoria_material` = ?,`titulo_material` = ? WHERE `materiales`.`titulo_material` = ?";					
			PreparedStatement pStmt = c.prepareStatement(sql);
			pStmt.setString(1, matInst.getDescripcion());
			pStmt.setString(2, matInst.getFuente());
			pStmt.setString(3, matInst.getEnlace());
			pStmt.setString(4, matInst.getProcedencia());
			pStmt.setBoolean(5, matInst.esPrioritario());
			pStmt.setInt(6, new CategoriaDAO().buscarCategoria(matInst.getDescripcionCategoria()));
			pStmt.setString(7, matInst.getTitulo());
			pStmt.setString(8, tituloAnterior);
			filasAfectadas = pStmt.executeUpdate();
			if (filasAfectadas > 0) {
				System.out.println("Nuevo material por propuesta pendiente insertado a las ["
						+ new SimpleDateFormat("yyyyMMdd_HHmmss").format(Calendar.getInstance().getTime()) + "]");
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
	
	public boolean guardarMaterialInstitucional(MaterialInstitucional matInst) {
		int filasAfectadas = 0;
		Connection c = null;
		try {
			c = conectar();
			String sql = "INSERT INTO `democesi`.`materiales`(`descripcion_material`,`fuente_material`,`enlace_material`,`procedencia_material`,`prioridad_material`,`categoria_material`, `titulo_material`)VALUES(?,?,?,?,?,?,?)";
			PreparedStatement pStmt = c.prepareStatement(sql);
			pStmt.setString(1, matInst.getDescripcion());
			pStmt.setString(2, matInst.getFuente());
			pStmt.setString(3, matInst.getEnlace());
			pStmt.setString(4, matInst.getProcedencia());
			pStmt.setBoolean(5, matInst.esPrioritario());
			pStmt.setInt(6, new CategoriaDAO().buscarCategoria(matInst.getDescripcionCategoria()));
			pStmt.setString(7, matInst.getTitulo());
			filasAfectadas = pStmt.executeUpdate();
			if (filasAfectadas > 0) {
				System.out.println("Nuevo material institucional pendiente insertado a las ["
						+ new SimpleDateFormat("yyyyMMdd_HHmmss").format(Calendar.getInstance().getTime()) + "]");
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
