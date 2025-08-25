package test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import dao.PropuestaDAO;
import junit.framework.Assert;
import modelo.Propuesta;

class testeoPropuestas {

	@Test
	void test() {
		Propuesta p= new Propuesta();
		p.setTitulo("Duki");
		PropuestaDAO pro=new PropuestaDAO();
		assertEquals(12,pro.buscarIdDePropuesta(p));
	}

}
