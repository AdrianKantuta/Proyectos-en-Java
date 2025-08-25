package vista;

import javax.swing.JPanel;
import javax.swing.JButton;
import javax.swing.JTextField;

import dao.EstudianteDAO;
import modelo.Estudiante;

import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.awt.event.ActionEvent;
import javax.swing.JLabel;

public class Jprincipal extends JPanel {
	private JTextField textNombre;
	private JTextField textSudni;

	/**
	 * Create the panel.
	 */
	public Jprincipal() {
		setLayout(null);
		textNombre = new JTextField();
		textNombre.setBounds(186, 77, 99, 20);
		add(textNombre);
		textNombre.setColumns(10);

		JButton btnAgregar = new JButton("Agregar");
		btnAgregar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				// System.out.println("se pudrio todo");
				// System.out.println(textNombre.getText());
				/*
				 * String url = "jdbc:mysql://localhost:3306/ej1_51"; String usr = "root";
				 * String pass = "admin"; String nombre= textNombre.getText(); int dni=
				 * Integer.valueOf(textSudni.getText());
				 * 
				 * Connection c = null; try { c = DriverManager.getConnection(url, usr, pass);
				 * 
				 * Statement stmt =c.createStatement(); String
				 * sql="INSERT INTO estudiantes(nombre, dni) VALUES(?,?);"; PreparedStatement
				 * pStmt= c.prepareStatement(sql); pStmt.setString(1,nombre); pStmt.setInt(2,
				 * dni); pStmt.executeUpdate(); } catch (SQLException e1) {
				 * e1.printStackTrace(); } finally { if (c != null) try { c.close(); } catch
				 * (SQLException e1) { e1.printStackTrace(); } }
				 */
				String nombre= textNombre.getText();
				int dni=Integer.valueOf(textSudni.getText());
				Estudiante estudiante = new Estudiante(nombre, dni);
				EstudianteDAO eDAO =new EstudianteDAO();
				eDAO.guardar(estudiante);
			}
		});

		btnAgregar.setBounds(55, 223, 89, 23);
		add(btnAgregar);

		JLabel Consigna = new JLabel("Ponga su nombre");
		Consigna.setBounds(186, 52, 116, 14);
		add(Consigna);

		textSudni = new JTextField();
		textSudni.setBounds(186, 154, 99, 20);
		add(textSudni);
		textSudni.setColumns(10);

		JLabel Consigna2 = new JLabel("Ponga su DNI");
		Consigna2.setBounds(186, 129, 99, 14);
		add(Consigna2);

		JButton btnActualizar = new JButton("Actualizar");
		btnActualizar.addActionListener(new ActionListener() {

			public void actionPerformed(ActionEvent e) {

			}
		});

		btnActualizar.setBounds(186, 223, 89, 23);
		add(btnActualizar);

		JButton btnEliminar = new JButton("Eliminar");
		btnEliminar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String nombre= textNombre.getText();
				int dni=Integer.valueOf(textSudni.getText());
				Estudiante estudiante = new Estudiante(nombre, dni);
				EstudianteDAO eDAO =new EstudianteDAO();
				eDAO.eliminar(estudiante);
			}
		});
		btnEliminar.setBounds(317, 223, 89, 23);
		add(btnEliminar);

	}
}
