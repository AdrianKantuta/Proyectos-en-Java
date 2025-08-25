package ejemplo_Swing;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

import javax.swing.JFrame;

import vista.Jprincipal;
public class App {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		JFrame marco= new JFrame();
		marco.setBounds(0,0,800,600);
		marco.setVisible(true);
		marco.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		marco.setContentPane(new Jprincipal());
		marco.validate();
	}
}
