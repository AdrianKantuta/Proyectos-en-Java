package dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import modelo.Propuesta;

public class PropuestaDAO {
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
	public boolean guardar(Propuesta e) {

		int filasAfectadas = 0;
		Connection c = null;
		try {
			c = conectar();
			String sql = "INSERT INTO `democesi`.`propuestas`(`origen_propuesta`, `estado_propuesta`, `fecha_propuesta`,`descripcion_propuesta`,`motivacion_propuesta`,`motivo_propuesta`,`id_categoria_propuesta`,`titulo_propuesta`) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
			PreparedStatement pStmt = c.prepareStatement(sql);
			pStmt.setString(1, e.getOrigen());
			pStmt.setString(2, e.getEstado());
			pStmt.setDate(3, e.getFecha());
			pStmt.setString(4, e.getDescripcion());
			pStmt.setString(5, e.getMotivacion());
			pStmt.setString(6, e.getMotivo());
			pStmt.setInt(7, new CategoriaDAO().buscarCategoria(e.getDescripcionCategoria()));
			pStmt.setString(8, e.getTitulo());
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

	public boolean modificar(Propuesta e, String titulo) {

		int filasAfectadas = 0;
		Connection c = null;
		try {
			c = conectar();
			String sql = "UPDATE `democesi`.`propuestas` SET `origen_propuesta` = ?, `estado_propuesta` = ?, `fecha_propuesta` = ?, `descripcion_propuesta` = ?, `motivacion_propuesta` = ?, `motivo_propuesta` = ?, `id_categoria_propuesta` = ?, `titulo_propuesta` = ? WHERE `titulo_propuesta` = ?;";
			PreparedStatement pStmt = c.prepareStatement(sql);
			pStmt.setString(1, e.getOrigen());
			pStmt.setString(2, e.getEstado());
			pStmt.setDate(3, e.getFecha());
			pStmt.setString(4, e.getDescripcion());
			pStmt.setString(5, e.getMotivacion());
			pStmt.setString(6, e.getMotivo());
			pStmt.setInt(7, new CategoriaDAO().buscarCategoria(e.getDescripcionCategoria()));
			pStmt.setString(8, e.getTitulo());
			pStmt.setString(9, titulo);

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

	public boolean eliminar(String titulo) {

		int filasAfectadas = 0;
		Connection c = null;
		try {
			c = conectar();
			String sql = "DELETE FROM `democesi`.`propuestas` WHERE titulo_propuesta = ?;";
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

	public ArrayList<Propuesta> traerTodasLasPropuestas() {
		ArrayList<Propuesta> propuestas = new ArrayList<Propuesta>();
		Connection c = null;
		try {
			c = conectar();
			String sql = "SELECT `propuestas`.`origen_propuesta`,`propuestas`.`estado_propuesta`,`propuestas`.`fecha_propuesta`,`propuestas`.`descripcion_propuesta`,`propuestas`.`motivacion_propuesta`,`propuestas`.`motivo_propuesta`,`propuestas`.`id_categoria_propuesta`,`propuestas`.`titulo_propuesta` FROM `democesi`.`propuestas`";
			
			Statement stmt = c.createStatement();
			ResultSet rs = stmt.executeQuery(sql);

			while (rs.next()) {
				String origen = rs.getString("origen_propuesta");
				String estado = rs.getString("estado_propuesta");
				String descripcion = rs.getString("descripcion_propuesta");
				String motivacion = rs.getString("motivacion_propuesta");
				String motivo = rs.getString("motivo_propuesta");
				String titulo = rs.getString("titulo_propuesta");
				Date fecha = Date.valueOf(rs.getString("fecha_propuesta"));
				String categoria = new CategoriaDAO().buscarCategoria(rs.getInt("id_categoria_propuesta"));
				Propuesta pr = new Propuesta(titulo, estado, origen, fecha, descripcion, motivacion, motivo, categoria);
				propuestas.add(pr);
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
		return propuestas;

	}


}
