package vista;

import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import dao.CategoriaDAO;
import dao.PropuestaDAO;
import modelo.Categoria;
import modelo.Propuesta;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFrame;
import java.awt.event.ActionListener;
import java.text.ParseException;
import java.util.ArrayList;
import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.ParseException;
import java.awt.event.ActionEvent;
import javax.swing.JComboBox;


public class PropuestaAltaEdicion extends JPanel {
	private JTextField textFecha;
	private JTextField textDescripcion;
	private JTextField textMotivacion;
	private JTextField textOrigen;
	private JTextField textTitulo;
	private Propuesta pro;
	private JComboBox<String> comboBoxCategoria;
	private JTextField textMotivoRechazo;
	private boolean rechazado;
	private JButton btnRechazarPropuesta;
	private JButton btnAceptarPropuesta;
	private JTextField textArgumento;

	/**
	 * Create the panel.
	 */
	public PropuestaAltaEdicion() {
		setLayout(null);

		JLabel lblNewLabel_2 = new JLabel("fecha");
		lblNewLabel_2.setBounds(30, 104, 86, 14);
		add(lblNewLabel_2);

		JLabel lblNewLabel_3 = new JLabel("categoria");
		lblNewLabel_3.setBounds(144, 104, 125, 14);
		add(lblNewLabel_3);

		JLabel lblNewLabel_4 = new JLabel("descripcion");
		lblNewLabel_4.setBounds(30, 162, 85, 14);
		add(lblNewLabel_4);

		JLabel lblNewLabel_5 = new JLabel("motivacion");
		lblNewLabel_5.setBounds(144, 162, 85, 14);
		add(lblNewLabel_5);
		textOrigen = new JTextField();
		textOrigen.setBounds(30, 73, 86, 20);
		add(textOrigen);
		textOrigen.setColumns(10);

		textTitulo = new JTextField();
		textTitulo.setBounds(144, 73, 86, 20);
		add(textTitulo);
		textTitulo.setColumns(10);

		JLabel lblNewLabel_6 = new JLabel("Titulo");
		lblNewLabel_6.setBounds(144, 48, 46, 14);
		add(lblNewLabel_6);

		JLabel lblNewLabel_7 = new JLabel("Origen");
		lblNewLabel_7.setBounds(30, 48, 46, 14);
		add(lblNewLabel_7);

		textFecha = new JTextField();
		textFecha.setBounds(30, 129, 86, 20);
		add(textFecha);
		textFecha.setColumns(10);

		textDescripcion = new JTextField();
		textDescripcion.setBounds(30, 187, 86, 57);
		add(textDescripcion);
		textDescripcion.setColumns(10);

		textMotivacion = new JTextField();
		textMotivacion.setBounds(144, 187, 86, 20);
		add(textMotivacion);
		textMotivacion.setColumns(10);

		comboBoxCategoria = new JComboBox<String>();
		comboBoxCategoria.setBounds(144, 128, 125, 22);
		CategoriaDAO cDao = new CategoriaDAO();
		ArrayList<Categoria> categorias = cDao.traerTodasLasCategoria();
		for (Categoria c : categorias) {
			comboBoxCategoria.addItem(c.getDescripcion());
		}
		add(comboBoxCategoria);

		JButton btn_Guardar = new JButton("Guardar");
		JButton btn_Volver = new JButton("Volver");
		btn_Volver.setBounds(381, 128, 89, 23);
		btn_Volver.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent ae) {
				JFrame marco = (JFrame) SwingUtilities.getWindowAncestor((JComponent) ae.getSource());
				marco.setContentPane(new PropuestaPanel());
				marco.validate();

			}
		});
		add(btn_Volver);

		btn_Guardar.setBounds(381, 95, 89, 23);
		btn_Guardar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent ae) {
				int estado;
				String titulo = textTitulo.getText();
				if (rechazado) {
					estado = new Propuesta().ESTADO_RECHAZADO;
				} else {
					estado = new Propuesta().ESTADO_PENDIENTE;
				}
				String origen = textOrigen.getText();
				String descripcionCategoria = comboBoxCategoria.getSelectedItem().toString();
				Date fecha = Date.valueOf(textFecha.getText());
				String descripcion = textDescripcion.getText();
				String motivacion = textMotivacion.getText();
				String motivo;
				String argumento = textArgumento.getText();
				if (rechazado) {
					motivo = textMotivoRechazo.getText();
				} else {
					motivo = null;
				}
				Propuesta nuevaPropuesta = new Propuesta(titulo, estado, origen, fecha, descripcion, motivacion,
						motivo, descripcionCategoria, argumento);
				PropuestaDAO pDao = new PropuestaDAO();
				if (esEdicion() == true) {
					pDao.modificar(nuevaPropuesta, pro.getTitulo());
				} else {

					pDao.guardar(nuevaPropuesta);
				}
				JFrame marco = (JFrame) SwingUtilities.getWindowAncestor((JComponent) ae.getSource());
				marco.setContentPane(new PropuestaPanel());
				marco.validate();
			}
		});
		add(btn_Guardar);
		
		JLabel lblNewLabel = new JLabel("Argumento");
		lblNewLabel.setBounds(279, 48, 64, 14);
		add(lblNewLabel);
		
		textArgumento = new JTextField();
		textArgumento.setBounds(253, 73, 114, 33);
		add(textArgumento);
		textArgumento.setColumns(10);

	}

	public PropuestaAltaEdicion(Propuesta pro) {
		this();
		btnRechazarPropuesta = new JButton("Rechazar");
		btnAceptarPropuesta = new JButton("Aprobar");
		add(btnRechazarPropuesta);
		add(btnAceptarPropuesta);

		this.pro = pro;
		textFecha.setText(pro.getFecha().toString());
		textDescripcion.setText(pro.getDescripcion());
		textMotivacion.setText(pro.getMotivacion());
		textOrigen.setText(pro.getOrigen());
		textTitulo.setText(pro.getTitulo());
		comboBoxCategoria.setSelectedItem(pro.getDescripcionCategoria());
		textArgumento.setText(pro.getArgumento());
		if(pro.getEstado()==pro.ESTADO_RECHAZADO) {
			JLabel lblNewLabel_9 = new JLabel("Motivo");
			lblNewLabel_9.setBounds(301,156,46,14);
			textMotivoRechazo = new JTextField();
			textMotivoRechazo.setText(pro.getMotivo());
			textMotivoRechazo.setBounds(301,170,89,23);
			textMotivoRechazo.setColumns(10);
			add(textMotivoRechazo);
			add(lblNewLabel_9);	
		}
		
		btnRechazarPropuesta.setBounds(132, 266, 167, 23);
		btnRechazarPropuesta.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent ae) {
				JLabel lblNewLabel_9 = new JLabel("Motivo");
				lblNewLabel_9.setBounds(301,156,46,14);
				add(lblNewLabel_9);
				textMotivoRechazo = new JTextField();
				textMotivoRechazo.setBounds(301,170,89,23);
				textMotivoRechazo.setColumns(10);
				add(textMotivoRechazo);
				rechazado = true;		
				remove(btnRechazarPropuesta);
				remove(btnAceptarPropuesta);
				repaint();
			}
		});
		
		btnAceptarPropuesta.setBounds(160, 227, 125, 23);
		btnAceptarPropuesta.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String titulo = textTitulo.getText();
				int estado = new Propuesta().ESTADO_APROBADO;
				String origen = textOrigen.getText();
				Date fecha = Date.valueOf(textFecha.getText());
				String descripcion = textDescripcion.getText();
				String motivacion = textMotivacion.getText();
				String motivo = null;
				String descripcionCategoria = comboBoxCategoria.getSelectedItem().toString();
				String argumento = textArgumento.getText();
				Propuesta p = new Propuesta(titulo, estado, origen, fecha, descripcion, motivacion, motivo,descripcionCategoria, argumento);
				PropuestaDAO pDao = new PropuestaDAO();
				pDao.modificar(p, titulo);
				JFrame marco = (JFrame) SwingUtilities.getWindowAncestor((JComponent) e.getSource());
				marco.setContentPane(new AgregarPropuesta(p));
				marco.validate();
			}
		
		});

		
	}
	public boolean esEdicion() {
		return this.pro != null;

	}
}
