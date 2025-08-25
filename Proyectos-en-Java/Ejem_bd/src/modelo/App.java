package modelo;

import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Connection;
import java.sql.Statement;
public class App {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String url = "jdbc:mysql://localhost:3306/ej1_51";
		String usr = "root";
		String pass = "admin";
		Connection c = null;
		try {
			c = DriverManager.getConnection(url, usr, pass);
			Statement stmt =c.createStatement();
			int filasAfectadas = stmt.executeUpdate("INSERT INTO Mitab(laMitablacol) VALUES('5toDesdeApp2')");
			if(filasAfectadas == 1 ) {
				System.out.println("Funciona");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			if (c != null)
				try {
					c.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
		}
	}

}
