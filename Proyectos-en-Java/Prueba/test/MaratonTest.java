import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import modelo.Maratonista;

class MaratonTest {

	@Test
	void EncontraElqueCorreConVentaja() {
		Maratonista p = new Maratonista ("Rodigo");
		p.setContactos(true);
		p.setHorasDiariasDisponibleParaEntrenar(20);
		assertTrue(p.correConVentaja());
	}
	@Test
	void NotieneVentaja() {
		Maratonista p = new Maratonista ("Rodigo");
		p.setContactos(true);
		p.setHorasDiariasDisponibleParaEntrenar(2);
		assertFalse(p.correConVentaja());
	}
	@Test
	void TieneTiempoMaximoPeroNotieneContactos() {
		Maratonista p = new Maratonista ("Rodigo");
		p.setContactos(false);
		p.setHorasDiariasDisponibleParaEntrenar(20);
		assertFalse(p.correConVentaja());
	}

	@Test
	void TieneContactosPeroNoTieneTiempoMaximo() {
		Maratonista p = new Maratonista ("Rodigo");
		p.setContactos(true);
		p.setHorasDiariasDisponibleParaEntrenar(8);
		assertFalse(p.correConVentaja());
	}
	@Test
	void SoloTieneContactos() {
		Maratonista p = new Maratonista ("Rodigo");
		p.setContactos(true);
		assertTrue(p.isContactos());
	}
}
