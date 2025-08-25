package vista;

import javax.swing.JPanel;
import java.awt.FlowLayout;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;
import dao.PropuestaDAO;
import modelo.Propuesta;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.awt.event.ActionEvent;
import javax.swing.JTextPane;

public class PropuestaPanel extends JPanel {
	private JTable table;
	private ArrayList<Propuesta> propuestas;

	/**
	 * Create the panel.
	 */
	public PropuestaPanel() {
		setLayout(null);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(29, 71, 387, 293);
		add(scrollPane);
		
		table = new JTable();
		DefaultTableModel dataModel = new DefaultTableModel(
			new Object[][] {
			},
			new String[] {
				"Estado", "Fecha", "Titulo","Argumento"
			}
		);
		table.setModel(dataModel);
		scrollPane.setViewportView(table);
		JButton btnNewButton = new JButton("Crear Propuesta");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				JFrame marco = 
						(JFrame) SwingUtilities.getWindowAncestor((JComponent) e.getSource());
				marco.setContentPane(new PropuestaAltaEdicion());
				marco.validate();
			}
		});
		btnNewButton.setBounds(441, 82, 125, 23);
		add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton("Detalles");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				JFrame marco = (JFrame) SwingUtilities.getWindowAncestor((JComponent) e.getSource());
				marco.setContentPane(new PropuestaAltaEdicion(propuestasSeleccionado()));
				marco.validate();
			}
		});
		btnNewButton_1.setBounds(441, 132, 125, 23);
		add(btnNewButton_1);
		
		JButton btnNewButton_2 = new JButton("Eliminar");
		btnNewButton_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Propuesta e1 = propuestasSeleccionado();
				PropuestaDAO eDao = new PropuestaDAO();
				eDao.eliminar(e1.getTitulo());
				cargarTabla(dataModel);
			}
		});
		cargarTabla(dataModel);

		btnNewButton_2.setBounds(441, 185, 125, 23);
		add(btnNewButton_2);
		
		JLabel lblNewLabel = new JLabel("Tabla de las Propuestas");
		lblNewLabel.setBounds(29, 46, 150, 14);
		add(lblNewLabel);

	}
	private void cargarTabla(DefaultTableModel dataModel) {
		dataModel.setRowCount(0);
		PropuestaDAO eDao = new PropuestaDAO();
		propuestas = eDao.traerTodasLasPropuestas();
		for (Propuesta p : propuestas) {
			Object[] fila = new Object[] {TodosLosEstados(p), p.getFecha(),p.getTitulo(),p.getArgumento()};
			dataModel.addRow(fila);
		}
	}
	public String TodosLosEstados(Propuesta p) {
		if (p.getEstado()==p.ESTADO_APROBADO) {
			return "Aprobado";
		}
		if(p.getEstado()==p.ESTADO_RECHAZADO) {
			return"Rechazado";
		}
		return "Pendiente";
	}
	private Propuesta propuestasSeleccionado() {
		int filaSeleccionada = table.getSelectedRow();
		return propuestas.get(filaSeleccionada);
	}
}
