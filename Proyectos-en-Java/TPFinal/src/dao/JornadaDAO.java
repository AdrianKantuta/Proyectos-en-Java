package dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import modelo.Jornada;

public class JornadaDAO {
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
	public boolean guardar(Jornada e) {

		int filasAfectadas = 0;
		Connection c = null;
		try {
			c = conectar();
			String sql = "INSERT INTO `democesi`.`jornadas`(`objetivo_jornada`, `titulo_jornada`) VALUES (?, ?)";
			PreparedStatement pStmt = c.prepareStatement(sql);
			pStmt.setString(1, e.getObjetivo());
			pStmt.setString(2, e.getTitulo());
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

	public boolean modificar(Jornada e, String titulo) {

		int filasAfectadas = 0;
		Connection c = null;
		try {
			c = conectar();
			String sql = "UPDATE `democesi`.`jornadas` SET `objetivo_jornada` = ?,`titulo_jornada` = ? WHERE `titulo_jornada` = ?;";
			PreparedStatement pStmt = c.prepareStatement(sql);
			pStmt.setString(1, e.getObjetivo());
			pStmt.setString(2, e.getTitulo());
			pStmt.setString(3, titulo);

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
			String sql = "DELETE FROM `democesi`.`jornadas` WHERE titulo_jornada = ?;";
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

	public ArrayList<Jornada> traerTodasLasJornadas() {
		ArrayList<Jornada> propuestas = new ArrayList<Jornada>();
		Connection c = null;
		try {
			c = conectar();
			String sql = "SELECT `jornadas`.`objetivo_jornada`, `jornadas`.`titulo_jornada` FROM `democesi`.`jornadas`";
			Statement stmt = c.createStatement();
			ResultSet rs = stmt.executeQuery(sql);

			while (rs.next()) {
				String titulo = rs.getString("titulo_jornada");
				String objetivo = rs.getString("objetivo_jornada");
				Jornada pr = new Jornada(objetivo,titulo);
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
