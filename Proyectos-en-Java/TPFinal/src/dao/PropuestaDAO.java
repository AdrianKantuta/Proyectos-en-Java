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

import modelo.Material;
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
			String sql = "INSERT INTO `democesi`.`propuestas`(`origen_propuesta`, `estado_propuesta`, `fecha_propuesta`,`descripcion_propuesta`,`motivacion_propuesta`,`motivo_propuesta`,`id_categoria_propuesta`,`titulo_propuesta`,`argumento_propuesta`) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
			PreparedStatement pStmt = c.prepareStatement(sql);
			pStmt.setString(1, e.getOrigen());
			pStmt.setInt(2, e.getEstado());
			pStmt.setDate(3, e.getFecha());
			pStmt.setString(4, e.getDescripcion());
			pStmt.setString(5, e.getMotivacion());
			pStmt.setString(6, e.getMotivo());
			pStmt.setInt(7, new CategoriaDAO().buscarCategoria(e.getDescripcionCategoria()));
			pStmt.setString(8, e.getTitulo());
			pStmt.setString(9, e.getArgumento());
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
			String sql = "UPDATE `democesi`.`propuestas` SET `origen_propuesta` = ?, `estado_propuesta` = ?, `fecha_propuesta` = ?, `descripcion_propuesta` = ?, `motivacion_propuesta` = ?, `motivo_propuesta` = ?, `id_categoria_propuesta` = ?, `titulo_propuesta` = ? ,`argumento_propuesta` = ? WHERE `titulo_propuesta` = ?;";
			PreparedStatement pStmt = c.prepareStatement(sql);
			pStmt.setString(1, e.getOrigen());
			pStmt.setInt(2, e.getEstado());
			pStmt.setDate(3, e.getFecha());
			pStmt.setString(4, e.getDescripcion());
			pStmt.setString(5, e.getMotivacion());
			pStmt.setString(6, e.getMotivo());
			pStmt.setInt(7, new CategoriaDAO().buscarCategoria(e.getDescripcionCategoria()));
			pStmt.setString(8, e.getTitulo());
			pStmt.setString(9, e.getArgumento());
			pStmt.setString(10, titulo);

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
			String sql = "SELECT `propuestas`.`origen_propuesta`,`propuestas`.`estado_propuesta`,`propuestas`.`fecha_propuesta`,`propuestas`.`descripcion_propuesta`,`propuestas`.`motivacion_propuesta`,`propuestas`.`motivo_propuesta`,`propuestas`.`id_categoria_propuesta`,`propuestas`.`titulo_propuesta`,`propuestas`.`argumento_propuesta` FROM `democesi`.`propuestas`";
			
			Statement stmt = c.createStatement();
			ResultSet rs = stmt.executeQuery(sql);

			while (rs.next()) {
				String origen = rs.getString("origen_propuesta");
				int estado = rs.getInt("estado_propuesta");
				String descripcion = rs.getString("descripcion_propuesta");
				String motivacion = rs.getString("motivacion_propuesta");
				String motivo = rs.getString("motivo_propuesta");
				String titulo = rs.getString("titulo_propuesta");
				Date fecha = Date.valueOf(rs.getString("fecha_propuesta"));
				String categoria = new CategoriaDAO().buscarCategoria(rs.getInt("id_categoria_propuesta"));
				String argumento= rs.getString("argumento_propuesta");
				Propuesta pr = new Propuesta(titulo, estado, origen, fecha, descripcion, motivacion, motivo, categoria, argumento);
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
	public ArrayList<Propuesta> traerTodasLasPropuestas(int estadoAprobado) {
		String columnaMotivacion = "motivacion_propuesta";
		String columnaProcedencia = "procedencia_propuesta";
		ArrayList<Propuesta> propuestas = new ArrayList<Propuesta>();
		Connection c = null;
		try {
			c = conectar();
			String sql = "SELECT `propuestas`.`id_propuesta`,`propuestas`.`origen_propuesta`,`propuestas`.`estado_propuesta`,"
					+ "`propuestas`.`fecha_propuesta`,`propuestas`.`descripcion_propuesta`,`propuestas`.`motivacion_propuesta`,`propuestas`.`motivo_propuesta`,"
					+ "`propuestas`.`id_categoria_propuesta`,`propuestas`.`titulo_propuesta`,`propuestas`.`argumento_propuesta` FROM `democesi`.`propuestas`,"
					+ " where estado_propuesta = ?";
			PreparedStatement pStmt = c.prepareStatement(sql);
			pStmt.setInt(1, estadoAprobado);
			System.out.println("consulta ejecutada: " + pStmt.toString());
			ResultSet rs = pStmt.executeQuery();
			while (rs.next()) {
				String titulo = rs.getString("titulo_propuesta");
				String origen = rs.getString("origen_propuesta");
				int estado = rs.getInt("estado_propuesta");
				String categoria = new CategoriaDAO().buscarCategoria(rs.getInt("id_categoria_propuesta"));
				Date fecha = Date.valueOf(rs.getString("fecha_propuesta"));
				String descripcion = rs.getString("descripcion_propuesta");
				String motivacion = rs.getString("motivacion_propuesta");
				String motivo = rs.getString("motivo_propuesta");
				String argumento= rs.getString("argumento_propuesta");
				Propuesta pr = new Propuesta(titulo, estado, origen, fecha, descripcion, motivacion, motivo,categoria, argumento);
				propuestas.add(pr);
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
		return propuestas;
	}
public int buscarIdDePropuesta(Propuesta pro) {
	    int num =-1;
	 
		String columnaID = "id_propuesta";
		Connection c = null;
		try {
			c = conectar();
			String sql = "SELECT `propuestas`.`id_propuesta` FROM `democesi`.`propuestas` Where `propuestas`.`titulo_propuesta` = ?";
			PreparedStatement pStmt= c.prepareStatement(sql);
			pStmt.setString(1,pro.getTitulo());
			ResultSet rs =pStmt.executeQuery();
			while (rs.next()) {
				num = rs.getInt(columnaID);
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
	    return num;
}

	public ArrayList<Propuesta> traerTodasLasPropuestasIdYTitulo() {
		String columnaTitulo = "titulo_propuesta";
		String columnaID = "id_propuesta";
		ArrayList<Propuesta> propuestas = new ArrayList<Propuesta>();
		Connection c = null;
		try {
			c = conectar();
			String sql = "SELECT `propuestas`.`titulo_propuesta`, `propuestas`.`id_propuesta` FROM"
					+ " `democesi`.`propuestas`";
			Statement stmt = c.createStatement();
			ResultSet rs = stmt.executeQuery(sql);
			while (rs.next()) {
				String titulo = rs.getString(columnaTitulo);
				int id = rs.getInt(columnaID);
				Propuesta pr = new Propuesta(titulo);
				propuestas.add(pr);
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
		return propuestas;
	}

	public boolean guardarMaterialesAUnaPropuesta(ArrayList<Material> materialesElegidos, Propuesta propElegida) {
		int filasAfectadas = 0;
		Connection c = null;
		int idPropuestaElegida = buscarIdDePropuesta(propElegida);
		
		ArrayList<Material> materialesIDTitulo = new MaterialDAO().traerTodasLosMaterialesIdYTitulo();

		ArrayList<Material> materialesElegidosConIdYTitulo = new ArrayList<>();

		for (Material m : materialesElegidos) {
			for (Material mat : materialesIDTitulo) {
				if (m.getTitulo().equalsIgnoreCase(mat.getTitulo())) {
					materialesElegidosConIdYTitulo.add(mat);
				}
			}
		}
		for (Material m : materialesElegidosConIdYTitulo) {
			try {
				c = conectar();
				String sql = "INSERT INTO `democesi`.`materiales_propuestas` (`id_material`, `id_propuesta`) VALUES (?,?)";
				PreparedStatement pStmt = c.prepareStatement(sql);
				pStmt.setInt(1, new MaterialDAO().buscarIdDeMaterial(m));
				pStmt.setInt(2, idPropuestaElegida);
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
		}
		return filasAfectadas != 0;
	}

	/*public Propuesta traerUnaPropuestaSegunID(int idABuscar) {
		Propuesta propEncontrada = new Propuesta();
		String columnaIDPropuesta = "id_propuesta";
		ArrayList<Propuesta> propuestas = new ArrayList<Propuesta>();
		Connection c = null;
		try {
			c = conectar();
			String sql = "SELECT `propuestas`.`origen_propuesta`,`propuestas`.`estado_propuesta`,"
					+ "`propuestas`.`fecha_propuesta`,`propuestas`.`descripcion_propuesta`,`propuestas`.`motivacion_propuesta`,"
					+ "`propuestas`.`motivo_propuesta`,`propuestas`.`id_categoria_propuesta`,`propuestas`.`titulo_propuesta`, `propuestas`.`id_propuesta` FROM"
					+ " `democesi`.`propuestas`";
			Statement stmt = c.createStatement();

			ResultSet rs = stmt.executeQuery(sql);
			while (rs.next()) {
				String titulo = rs.getString("titulo_propuesta");
				String origen = rs.getString("origen_propuesta");
				int estado = Integer.parseInt(rs.getString("estado_propuesta"));
				String categoria = new CategoriaDAO().buscarCategoria(rs.getInt("id_categoria_propuesta"));
				Date fecha = Date.valueOf(rs.getString("fecha_propuesta"));
				String descripcion = rs.getString("descripcion_propuesta");
				String motivacion = rs.getString("motivacion_propuesta");
				String motivo = rs.getString("motivo_propuesta");
				int idProp = rs.getInt(columnaIDPropuesta);
				Propuesta pr = new Propuesta(titulo, estado, origen, fecha, descripcion, motivacion, motivo,categoria);
				pr.setId(idProp);
				propuestas.add(pr);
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
		for (Propuesta p : propuestas) {
			if (p.getId() == idABuscar) {
				propEncontrada = p;
			}
		}
		return propEncontrada;
	}*/

	public ArrayList<Propuesta> traerTodasLasPropuestasAprobadas() {
		return traerTodasLasPropuestas(Propuesta.ESTADO_APROBADO);
	}
	
	


}
