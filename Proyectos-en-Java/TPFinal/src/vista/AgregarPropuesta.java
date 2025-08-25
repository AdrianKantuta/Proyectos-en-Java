package vista;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import dao.MaterialDAO;
import dao.MaterialPorPropuestaDAO;
import dao.PropuestaDAO;
import vista.MaterialPanel;
import modelo.Material;
import modelo.MaterialPorPropuesta;
import modelo.Propuesta;

public class AgregarPropuesta extends JPanel {
	private ArrayList<Material> materiales;
	private JTextField textCategoriaDePropuesta;
	/**
	 * Create the panel.
	 */
	public AgregarPropuesta(Propuesta p) {
		setLayout(null);

		JLabel lblNewLabel_1 = new JLabel("Selecciona una material para agregar la propuesta");
		lblNewLabel_1.setBounds(52, 30, 378, 14);
		add(lblNewLabel_1);
		JButton btn_AgregarASeleccionados = new JButton("Agregar");
		btn_AgregarASeleccionados.setBounds(369, 153, 86, 23);
		add(btn_AgregarASeleccionados);

		JButton btn_Volver = new JButton("Volver");
		btn_Volver.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent ae) {
				JFrame marco = (JFrame) SwingUtilities.getWindowAncestor((JComponent) ae.getSource());
				marco.setContentPane(new MaterialPanel());
				marco.validate();
			}
		});
		btn_Volver.setBounds(369, 187, 86, 23);
		add(btn_Volver);

		DefaultListModel<String> l1 = new DefaultListModel<>();
		ArrayList<MaterialPorPropuesta> materiales = new ArrayList<>();
		materiales = new MaterialPorPropuestaDAO().traerTodasLosMaterialesPropCompletos();
		for (MaterialPorPropuesta m : materiales) {
			if (m.getDescripcionCategoria().equalsIgnoreCase(p.getDescripcionCategoria())) {
				l1.addElement(m.getTitulo());
			}
		}
		JList<String> list = new JList<String>(l1);
		list.setBounds(39, 55, 320, 199);
		add(list);

		JLabel lblCategoriaDePropuesta = new JLabel("Categoria:");
		lblCategoriaDePropuesta.setBounds(380, 98, 69, 14);
		add(lblCategoriaDePropuesta);

		textCategoriaDePropuesta = new JTextField();
		textCategoriaDePropuesta.setEditable(false);
		textCategoriaDePropuesta.setBounds(369, 123, 86, 20);
		textCategoriaDePropuesta.setText(p.getDescripcionCategoria());
		add(textCategoriaDePropuesta);
		textCategoriaDePropuesta.setColumns(10);
		
		btn_AgregarASeleccionados.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent ae) {
				// TODO Auto-generated method stub
				List<String> seleccionados = list.getSelectedValuesList();
				ArrayList<Material> materialesElegidos = new ArrayList<Material>();
				ArrayList<Material> materiales = new ArrayList<>();
				materiales = new MaterialDAO().traerTodasLosMateriales();
				for (Object o : seleccionados) {
					for (Material m : materiales) {
						if (o.toString().equalsIgnoreCase(m.getTitulo())) { 
							materialesElegidos.add(m);
						}
					}
				}
				new PropuestaDAO().guardarMaterialesAUnaPropuesta(materialesElegidos, p);
				JFrame marco = (JFrame) SwingUtilities.getWindowAncestor((JComponent) ae.getSource());
				marco.setContentPane(new PropuestaPanel());
				marco.validate();
			}
		});
	}
}
