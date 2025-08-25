package app;

import javax.swing.JFrame;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;

import vista.MaterialPanel;
import vista.PropuestaPanel;

public class AppDEMOESI {
	public static void main(String[] args) {
		JFrame marco = new JFrame();
		marco.setBounds(0, 0, 800, 600);
		marco.setVisible(true);
		marco.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		JMenuBar jMb = new JMenuBar();
		marco.setJMenuBar(jMb);
		JMenuItem menuMaterial = new JMenuItem("Material");
		menuMaterial.setSelected(true);
		JMenuItem menuPropuesta = new JMenuItem("Propuesta");
		menuPropuesta.setSelected(true);
		jMb.add(menuMaterial);
		jMb.add(menuPropuesta);
		marco.getContentPane().setLayout(null);
		marco.setVisible(true);
		menuPropuesta.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
		marco.setContentPane(new PropuestaPanel());		
		marco.validate();
			}
		});
		menuMaterial.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
		marco.setContentPane(new MaterialPanel());		
		marco.validate();
			}
		});
	}
}
