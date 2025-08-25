import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import AliciaparteArray.Personaje;
import AliciaparteArray.Libro;
import java.util.ArrayList;
class TestLibro {

	@Test
	void hayNormalPorqueExisteUnPersonajeNormal() {
		Personaje p1 = new Personaje("Ariel", 9, 599, -1);
		Personaje p2 = new Personaje("Lucas", 299, 399, -1);
		Personaje p3 = new Personaje("Javier", 499, 299, -1);
		Libro libro = new Libro();
		libro.agragar(p1);
		libro.agragar(p2);
		libro.agragar(p3);
		ArrayList<Personaje> normalesEsperados = new ArrayList<Personaje>();
		normalesEsperados.add(p1);
		assertEquals(normalesEsperados, libro.sonNormales());
	}

	@Test
	void hayNormalPorqueExisteMasDe1PersonajeNormal() {
		Personaje pLindo = new Personaje("Ariel", 9, 599, -1);
		Personaje p2Lindo = new Personaje("Lucas", 8, 599, -1);
		Personaje pNoLindo = new Personaje("Javier", 499, 299, -1);
		Libro libro = new Libro();
		libro.agragar(pLindo);
		libro.agragar(p2Lindo);
		libro.agragar(pNoLindo);
		ArrayList<Personaje> normalesEsperados = new ArrayList<Personaje>();
		normalesEsperados.add(pLindo);
		normalesEsperados.add(p2Lindo);
		assertEquals(normalesEsperados, libro.sonNormales());
	}

	@Test
	void noHayNormalesPorqueNoExisteUnPersonajeNormal() {
		Personaje pLindo = new Personaje("Ariel", 499, 599, -1);
		Personaje p2Lindo = new Personaje("Lucas", 299, 399, -1);
		Personaje pNoLindo = new Personaje("Javier", 499, 299, -1);
		Libro libro = new Libro();
		libro.agragar(pLindo);
		libro.agragar(p2Lindo);
		libro.agragar(pNoLindo);
		ArrayList<Personaje> normalesEsperados = new ArrayList<Personaje>();
		assertEquals(normalesEsperados, libro.sonNormales());
	}

	// Pruebas del metodo personaesLindos()
	@Test
	void unSoloPersonajeDe3EsLindo() {
		Personaje pLindo = new Personaje("Ariel", 499, 599, -1);
		Personaje pNoLindo = new Personaje("Lucas", 90, 599, -1);
		Personaje pNoLindo2 = new Personaje("Javier", 99, 299, -1);
		Libro libro = new Libro();
		libro.agragar(pLindo);
		libro.agragar(pNoLindo);
		libro.agragar(pNoLindo2);
		assertEquals(true, libro.Maspersonajeslindos());
	}

	@Test
	void dosPersonajesDe3SonPersonajesLindos() {
		Personaje pLindo = new Personaje("Ariel", 499, 599, -1);
		Personaje p2Lindo = new Personaje("Lucas", 490, 599, -1);
		Personaje pNoLindo = new Personaje("Javier", 99, 299, -1);
		Libro libro = new Libro();
		libro.agragar(pLindo);
		libro.agragar(p2Lindo);
		libro.agragar(pNoLindo);
		assertEquals(true, libro.Maspersonajeslindos());
	}

	@Test
	void ningunPersonajeDe3EsLindo() {
		Personaje pNoLindo = new Personaje("Ariel", 99, 599, -1);
		Personaje pNoLindo2 = new Personaje("Lucas", 90, 599, -1);
		Personaje pNoLindo3 = new Personaje("Javier", 99, 299, -1);
		Libro libro = new Libro();
		libro.agragar(pNoLindo);
		libro.agragar(pNoLindo2);
		libro.agragar(pNoLindo3);
		assertEquals(false, libro.Maspersonajeslindos());
	}

	// Pruebas del metodo cantidadDePersonajesEnMaravilla()
	@Test
	void laCantidadDePersonajesEnMaravillaEs0() {

		Personaje pLindo = new Personaje("Ariel", 499, 599, 1);
		Personaje p2Lindo = new Personaje("Lucas", 299, 399, 1);
		Personaje pNoLindo = new Personaje("Javier", 499, 299, 1);
		Libro libro = new Libro();
		libro.agragar(pLindo);
		libro.agragar(p2Lindo);
		libro.agragar(pNoLindo);
		assertEquals(0, libro.PersonajeEnMarabilla());
	}

	@Test
	void laCantidadDePersonajesEnMaravillaEs1() {
		Personaje pLindo = new Personaje("Ariel", 499, 599, -1);
		Personaje p2Lindo = new Personaje("Lucas", 299, 399, 1);
		Personaje pNoLindo = new Personaje("Javier", 499, 299, 1);
		Libro libro = new Libro();
		libro.agragar(pLindo);
		libro.agragar(p2Lindo);
		libro.agragar(pNoLindo);
		assertEquals(1, libro.PersonajeEnMarabilla());
	}

	@Test
	void laCantidadDePersonajesEnMaravillaEs3() {
		Personaje pLindo = new Personaje("Ariel", 499, 599, -1);
		Personaje p2Lindo = new Personaje("Lucas", 299, 399, -1);
		Personaje pNoLindo = new Personaje("Javier", 499, 299, -1);
		Libro libro = new Libro();
		libro.agragar(pLindo);
		libro.agragar(p2Lindo);
		libro.agragar(pNoLindo);
		assertEquals(3, libro.PersonajeEnMarabilla());
	}

	// Pruebas del metodo mayorCantidadDeLocura
	@Test
	void p1EsElPersonajeConMayorCantidadDeLocura() {
		Personaje p1 = new Personaje("Ariel", 499, 599, -1);
		Personaje p2 = new Personaje("Lucas", 299, 399, -1);
		Personaje p3 = new Personaje("Javier", 400, 299, -1);
		Libro libro = new Libro();
		libro.agragar(p1);
		libro.agragar(p2);
		libro.agragar(p3);
		assertEquals(p1, libro.mayorCantidadDeLocura());
	}

	@Test
	void p2EsElPersonajeConMayorCantidadDeLocura() {
		Personaje p1 = new Personaje("Ariel", 299, 599, -1);
		Personaje p2 = new Personaje("Lucas", 499, 399, -1);
		Personaje p3 = new Personaje("Javier", 400, 299, -1);
		Libro libro = new Libro();
		libro.agragar(p1);
		libro.agragar(p2);
		libro.agragar(p3);
		assertEquals(p2, libro.mayorCantidadDeLocura());
	}

	@Test
	void p3EsElPersonajeConMayorCantidadDeLocura() {
		Personaje p1 = new Personaje("Ariel", 299, 599, -1);
		Personaje p2 = new Personaje("Lucas", 299, 399, -1);
		Personaje p3 = new Personaje("Javier", 499, 299, -1);
		Libro libro = new Libro();
		libro.agragar(p1);
		libro.agragar(p2);
		libro.agragar(p3);
		assertEquals(p3, libro.mayorCantidadDeLocura());
	}

	// Pruebas del Metodo masLindosQueNormales
	@Test
	void hayMasPersonajesLindosQueNormalesPorqueHay2LindosY1Normal() {
		Personaje pLindo = new Personaje("Ariel", 499, 599, -1);
		Personaje p2Lindo = new Personaje("Lucas", 499, 399, -1);
		Personaje pNormal = new Personaje("Javier", 9, 300, -1);
		Libro libro = new Libro();
		libro.agragar(pLindo);
		libro.agragar(p2Lindo);
		libro.agragar(pNormal);
		assertEquals(true, libro.Maspersonajeslindos());
	}

	@Test
	void hayMasPersonajesLindosQueNormalesPorqueHay3LindosY0Normal() {
		
		Personaje pLindo = new Personaje("Ariel", 499, 599, -1);
		Personaje p2Lindo = new Personaje("Lucas", 499, 399, -1);
		Personaje p3Lindo = new Personaje("Javier", 499, 560, -1);
		Libro libro = new Libro();
		libro.agragar(pLindo);
		libro.agragar(p2Lindo);
		libro.agragar(p3Lindo);
		assertEquals(true, libro.Maspersonajeslindos());
	}

	@Test
	void noHayMasPersonajesLindosQueNormalesPorqueHay0LindosY3Normales() {
		
		Personaje pLindo = new Personaje("Ariel", 99, 599, -1);
		Personaje p2Lindo = new Personaje("Lucas", 99, 599, -1);
		Personaje p3Lindo = new Personaje("Javier", 99, 560, -1);
		Libro libro = new Libro();
		libro.agragar(pLindo);
		libro.agragar(p2Lindo);
		libro.agragar(p3Lindo);
		assertEquals(false, libro.Maspersonajeslindos());
	}

	
	@Test
	void noHayMasPersonajesLindosQueNormalesPorqueHay1LindoY2Normales() {

		Personaje pLindo = new Personaje("Ariel", 499, 599, -1);
		Personaje pNormal = new Personaje("Lucas", 9, 599, -1);
		Personaje p2Normal = new Personaje("Javier", 9, 560, -1);
		Libro libro = new Libro();
		libro.agragar(pLindo);
		libro.agragar(pNormal);
		libro.agragar(p2Normal);
		assertEquals(false, libro.Maspersonajeslindos());
	}

}
