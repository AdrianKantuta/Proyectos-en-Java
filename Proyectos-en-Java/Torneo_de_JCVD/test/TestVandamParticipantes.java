import static org.junit.jupiter.api.Assertions.*;
import TorneoVandammedeotraforma.Personaje;
import org.junit.jupiter.api.Test;

class TestVandamParticipantes {
	//TestInsecto
	@Test
	void PersonajeNoesUnInsecto() {
		Personaje p = new Personaje("Pedro", 500, " ");
		assertFalse(p.esInsecto());
	}
	@Test
	void PersonajeEsUnInsecto() {
		Personaje p = new Personaje("Pedro", 300, " ");
		assertTrue(p.esInsecto());
	}
	//Test esChuckNorris
	@Test
	void PersonajeEsChuckNorris() {
		Personaje p = new Personaje("Pedro", 500, " ");
		assertFalse(p.esChuckNorris(20));
	}
	
}
