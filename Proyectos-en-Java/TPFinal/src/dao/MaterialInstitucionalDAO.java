package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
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
	
	public boolean guardarMaterialInstitucionalModificado(MaterialInstitucional Inst, String titulo) {
		int filasAfectadas = 0;
		Connection c = null;
		try {
			c = conectar();
			String sql = "UPDATE `democesi`.`materiales` SET `descripcion_material` = ?,`fuente_material` = ?,`enlace_material` = ?,`procedencia_material` = ?,`prioridad_material` = ?,`categoria_material` = ?,`titulo_material` = ? WHERE `materiales`.`titulo_material` = ?";					
			PreparedStatement pStmt = c.prepareStatement(sql);
			pStmt.setString(1, Inst.getDescripcion());
			pStmt.setString(2, Inst.getFuente());
			pStmt.setString(3, Inst.getEnlace());
			pStmt.setString(4, Inst.getProcedencia());
			pStmt.setBoolean(5, Inst.esPrioritario());
			pStmt.setInt(6, new CategoriaDAO().buscarCategoria(Inst.getDescripcionCategoria()));
			pStmt.setString(7, Inst.getTitulo());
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
	
	public boolean guardarMaterialInstitucional(MaterialInstitucional Inst) {
		int filasAfectadas = 0;
		Connection c = null;
		try {
			c = conectar();
			String sql = "INSERT INTO `democesi`.`materiales`(`descripcion_material`,`fuente_material`,`enlace_material`,`procedencia_material`,`prioridad_material`,`categoria_material`, `titulo_material`)VALUES(?,?,?,?,?,?,?)";
			PreparedStatement pStmt = c.prepareStatement(sql);
			pStmt.setString(1, Inst.getDescripcion());
			pStmt.setString(2, Inst.getFuente());
			pStmt.setString(3, Inst.getEnlace());
			pStmt.setString(4, Inst.getProcedencia());
			pStmt.setBoolean(5, Inst.esPrioritario());
			pStmt.setInt(6, new CategoriaDAO().buscarCategoria(Inst.getDescripcionCategoria()));
			pStmt.setString(7, Inst.getTitulo());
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
}
