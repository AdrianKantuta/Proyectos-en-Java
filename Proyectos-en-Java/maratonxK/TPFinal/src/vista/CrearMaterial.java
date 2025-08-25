package vista;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import dao.CategoriaDAO;
import dao.MaterialInstitucionalDAO;
import dao.MaterialPorPropuestaDAO;
import modelo.Categoria;
import modelo.Material;
import modelo.MaterialInstitucional;
import modelo.MaterialPorPropuesta;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;


public class CrearMaterial extends JPanel {
	private JTextField textTitulo;
	private JTextField textEnlace;
	private JTextField textFuente;
	private JTextField textDescripcion;
	private JTextField textProcedencia;
	private JCheckBox chckbxInstitucional;
	private JCheckBox chckbxPrioritario;
	private JComboBox<String> comboBoxCategoria;
	private Material material;

	/**
	 * Create the panel.
	 */
	public CrearMaterial() {
		setLayout(null);

		JLabel lblNewLabel_2 = new JLabel("Titulo");
		lblNewLabel_2.setBounds(10, 49, 46, 14);
		add(lblNewLabel_2);

		JLabel lblNewLabel_4 = new JLabel("Categoria");
		lblNewLabel_4.setBounds(193, 49, 105, 14);
		add(lblNewLabel_4);

		JLabel lblNewLabel_5 = new JLabel("Enlace");
		lblNewLabel_5.setBounds(10, 74, 46, 14);
		add(lblNewLabel_5);

		JLabel lblNewLabel_6 = new JLabel("funete");
		lblNewLabel_6.setBounds(10, 106, 46, 14);
		add(lblNewLabel_6);

		JLabel lblNewLabel_7 = new JLabel("Descripcion");
		lblNewLabel_7.setBounds(10, 138, 95, 14);
		add(lblNewLabel_7);

		JLabel lblNewLabel_8 = new JLabel("Institucional");
		lblNewLabel_8.setBounds(193, 115, 78, 14);
		add(lblNewLabel_8);

		textTitulo = new JTextField();
		textTitulo.setBounds(66, 46, 86, 20);
		add(textTitulo);
		textTitulo.setColumns(10);

		textEnlace = new JTextField();
		textEnlace.setBounds(66, 71, 86, 20);
		add(textEnlace);
		textEnlace.setColumns(10);

		textFuente = new JTextField();
		textFuente.setBounds(66, 103, 86, 20);
		add(textFuente);
		textFuente.setColumns(10);

		textDescripcion = new JTextField();
		textDescripcion.setBounds(10, 158, 142, 38);
		add(textDescripcion);
		textDescripcion.setColumns(10);

		chckbxInstitucional = new JCheckBox("");
		chckbxInstitucional.setBounds(265, 111, 26, 23);
		chckbxInstitucional.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent ae) {
				textProcedencia = new JTextField();
				textProcedencia.setBounds(193, 190, 86, 67);
				add(textProcedencia);
				textProcedencia.setColumns(10);

				JLabel lblNewLabel_9 = new JLabel(" prioritario");
				lblNewLabel_9.setBounds(191,138,78,14);
				add(lblNewLabel_9);

				chckbxPrioritario = new JCheckBox("");
				chckbxPrioritario.setBounds(265, 157, 40, 23);
				add(chckbxPrioritario);
				JLabel lblNewLabel_10 = new JLabel("procedecia");
				lblNewLabel_10.setBounds(193, 158, 78, 14);
				add(lblNewLabel_10);
				JFrame marco = (JFrame) SwingUtilities.getWindowAncestor((JComponent) ae.getSource());
				marco.repaint();
			}
		});
		add(chckbxInstitucional);
		comboBoxCategoria = new JComboBox<String>();
		comboBoxCategoria.setBounds(193, 74, 142, 22);
		CategoriaDAO cDao = new CategoriaDAO();
		ArrayList<Categoria> categorias = cDao.traerTodasLasCategoria();
		for (Categoria c : categorias) {
			comboBoxCategoria.addItem(c.getDescripcion());
		}
		add(comboBoxCategoria);
		add(comboBoxCategoria);

		JButton btn_Volver = new JButton("Volver");
		btn_Volver.setBounds(378, 102, 89, 23);
		add(btn_Volver);
		btn_Volver.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent ae) {
				JFrame marco = (JFrame) SwingUtilities.getWindowAncestor((JComponent) ae.getSource());
				marco.setContentPane(new MaterialPanel());
				marco.validate();
			}
		});

		JButton btn_Aceptar = new JButton("Guardar");
		btn_Aceptar.setBounds(378, 70, 89, 23);
		add(btn_Aceptar);
		btn_Aceptar.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent ae) {
				if (esEdicion() == false) {
					String descripcion = textDescripcion.getText();
					String fuente = textFuente.getText();
					String enlace = textEnlace.getText();
					String procedencia = null;
					boolean prioridad = false;
					try {
						procedencia = textProcedencia.getText();
						prioridad = chckbxPrioritario.isSelected();
					} catch (Exception e) {
						// TODO: handle exception
					}
					String categoria = comboBoxCategoria.getSelectedItem().toString();
					String titulo = textTitulo.getText();
					if (chckbxInstitucional.isSelected()) {
						MaterialInstitucional matInst = new MaterialInstitucional(descripcion, fuente, enlace,
								procedencia, prioridad, categoria, titulo);
						MaterialInstitucionalDAO matInstDao = new MaterialInstitucionalDAO();
						matInstDao.guardarMaterialInstitucional(matInst);
					} else {
						MaterialPorPropuesta matProp = new MaterialPorPropuesta(titulo, descripcion, fuente, enlace,
								categoria);
						MaterialPorPropuestaDAO matPropDao = new MaterialPorPropuestaDAO();
						matPropDao.guardarMaterialInstitucional(matProp);
					}

					JFrame marco = (JFrame) SwingUtilities.getWindowAncestor((JComponent) ae.getSource());
					marco.setContentPane(new MaterialPanel());
					marco.repaint();
				} else {

					String descripcion = textDescripcion.getText();
					String fuente = textFuente.getText();
					String enlace = textEnlace.getText();
					String procedencia = null;
					boolean prioridad = false;
					try {
						procedencia = textProcedencia.getText();
						prioridad = chckbxPrioritario.isSelected();
					} catch (Exception e) {
						// TODO: handle exception
					}
					String categoria = comboBoxCategoria.getSelectedItem().toString();
					String titulo = textTitulo.getText();
					if (chckbxInstitucional.isSelected()) {
						MaterialInstitucional matInst = new MaterialInstitucional(descripcion, fuente, enlace,
								procedencia, prioridad, categoria, titulo);
						MaterialInstitucionalDAO matInstDao = new MaterialInstitucionalDAO();
						matInstDao.guardarMaterialInstitucionalModificado(matInst, titulo);
					} else {
						MaterialPorPropuesta matProp = new MaterialPorPropuesta(titulo, descripcion, fuente, enlace,
								categoria);
						MaterialPorPropuestaDAO matPropDao = new MaterialPorPropuestaDAO();
						matPropDao.guardarMateriaModificada(matProp, material.getTitulo());
					}
					JFrame marco = (JFrame) SwingUtilities.getWindowAncestor((JComponent) ae.getSource());
					marco.setContentPane(new MaterialPanel());
					marco.repaint();

				}
			}

		});

	}

	public CrearMaterial(MaterialPorPropuesta mat) {
		this();
		this.material = mat;
		textTitulo.setText(mat.getTitulo());
		textDescripcion.setText(mat.getDescripcion());
		textEnlace.setText(mat.getEnlace());
		textFuente.setText(mat.getFuente());
		comboBoxCategoria.setSelectedItem(mat.getDescripcionCategoria());
	}

	public CrearMaterial(MaterialInstitucional mat) {
		this();
		this.material = mat;
		textTitulo.setText(mat.getTitulo());
		textDescripcion.setText(mat.getDescripcion());
		textEnlace.setText(mat.getEnlace());
		textFuente.setText(mat.getFuente());
		comboBoxCategoria.setSelectedItem(mat.getDescripcionCategoria());
		try {
			chckbxInstitucional.setSelected(true);
			chckbxPrioritario = new JCheckBox();
			chckbxPrioritario.setBounds(277, 161, 40, 23);
			chckbxPrioritario.setSelected(mat.esPrioritario());
			add(chckbxPrioritario);
			JLabel lblNewLabel_9 = new JLabel("Prioritario");
			lblNewLabel_9.setBounds(193, 161, 78, 14);
			add(lblNewLabel_9);
			textProcedencia = new JTextField();
			textProcedencia.setBounds(193, 208, 86, 67);
			add(textProcedencia);
			textProcedencia.setColumns(10);
			textProcedencia.setText(mat.getProcedencia());
		} catch (Exception e) {
			// TODO: handle exception
		}
	}

	public boolean esEdicion() {
		return this.material != null;
	}
}
