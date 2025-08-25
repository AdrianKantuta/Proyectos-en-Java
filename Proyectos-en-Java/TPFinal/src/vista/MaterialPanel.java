package vista;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;
import dao.CategoriaDAO;
import dao.MaterialDAO;
import modelo.Categoria;
import modelo.Material;
import modelo.MaterialInstitucional;
import modelo.MaterialPorPropuesta;

public class MaterialPanel extends JPanel {
	private JTable table;
	private ArrayList<Material> materiales;

	/**
	 * Create the panel.
	 */
	public MaterialPanel() {
		setLayout(null);

		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 24, 365, 344);
		add(scrollPane);

		table = new JTable();
		DefaultTableModel dataModel = new DefaultTableModel(new Object[][] {

		}, new String[] { "Titulo", "Categoria", "Tipo", "Prioridad"});
		table.setModel(dataModel);
		scrollPane.setViewportView(table);
		cargarTabla(dataModel);

		JButton btnCrearMaterial = new JButton("Crear Material");
		btnCrearMaterial.setBounds(393, 81, 124, 23);
		btnCrearMaterial.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent ae) {
				JFrame marco = (JFrame) SwingUtilities.getWindowAncestor((JComponent) ae.getSource());
				marco.setContentPane(new CrearMaterial());
				marco.validate();

			}
		});
		add(btnCrearMaterial);

		JButton btnVerDetalles = new JButton("Detalles");
		btnVerDetalles.setBounds(395, 139, 122, 23);
		btnVerDetalles.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent ae) {
				String descripcion = MaterialSeleccionado().getDescripcion();
				String fuente = MaterialSeleccionado().getFuente();
				String enlace = MaterialSeleccionado().getEnlace();
				String procedencia = MaterialSeleccionado().getProcedencia();
				Boolean prioridad = MaterialSeleccionado().esPrioritario();
				String descripcionCategoria = MaterialSeleccionado().getDescripcionCategoria();
				String titulo = MaterialSeleccionado().getTitulo();
				if (MaterialSeleccionado().getTipo().equalsIgnoreCase(new MaterialPorPropuesta().getTipo())) {
					MaterialPorPropuesta matProp = new MaterialPorPropuesta(titulo, descripcion, fuente, enlace, descripcionCategoria);
					JFrame marco = (JFrame) SwingUtilities.getWindowAncestor((JComponent) ae.getSource());
					marco.setContentPane(new CrearMaterial(matProp));
					marco.validate();
				} else {
					MaterialInstitucional matInst = new MaterialInstitucional(descripcion, fuente, enlace, procedencia,prioridad, descripcionCategoria, titulo);
					JFrame marco = (JFrame) SwingUtilities.getWindowAncestor((JComponent) ae.getSource());
					marco.setContentPane(new CrearMaterial(matInst));
					marco.validate();

				}

			}
		});
		add(btnVerDetalles);

		JLabel lblNewLabel_1 = new JLabel("Tipo de Categoria");
		lblNewLabel_1.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_1.setBounds(395, 194, 124, 14);
		add(lblNewLabel_1);

		JComboBox<String> comboBoxCategorias = new JComboBox<String>();
		comboBoxCategorias.setBounds(395, 219, 122, 22);
		ArrayList<Categoria> categorias = new ArrayList<>();
		categorias = new CategoriaDAO().traerTodasLasCategoria();
		for (Categoria c : categorias) {
			comboBoxCategorias.addItem(c.getDescripcion());
		}
		add(comboBoxCategorias);
		
		JButton Eliminar = new JButton("Eliminar");
		Eliminar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Material m1= MaterialSeleccionado();
				MaterialDAO mDao= new MaterialDAO();
				mDao.eliminarMaterial(m1.getTitulo());
				cargarTabla(dataModel);
			}
		});
		Eliminar.setBounds(393, 277, 124, 23);
		add(Eliminar);
	}

	private void cargarTabla(DefaultTableModel dataModel) {
		dataModel.setRowCount(0);
		MaterialDAO mDao = new MaterialDAO();
		materiales = mDao.traerTodasLosMateriales();
		for (Material p : materiales) {
			Object[] fila = new Object[] { p.getTitulo(), p.getDescripcionCategoria(), p.getDescripcion(),
					p.esPrioritario(), p.getTipo() };
			dataModel.addRow(fila);
		}
	}

	private Material MaterialSeleccionado() {
		int filaSeleccionada = table.getSelectedRow();
		return materiales.get(filaSeleccionada);
	}
}
