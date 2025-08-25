package maratonxK;
import modelo.Maratonista;
import modelo.Maraton;
import java.util.ArrayList;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
class Test1 {

	@Test
	void tieneVentaja() {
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
	void TieneContactosPeroNotieneTiempoMaximo() {
		Maratonista p = new Maratonista ("Rodigo");
		p.setContactos(true);
		p.setHorasDiariasDisponibleParaEntrenar(8);
		assertFalse(p.correConVentaja());
	}
	@Test
	void EncontrarLosQueCorrenConVentaja() {
		Maratonista p = new Maratonista ("Rodigo");
		p.setContactos(true);
		p.setHorasDiariasDisponibleParaEntrenar(10);
		Maratonista p2 = new Maratonista ("Martinez");
		p2.setContactos(false);
		p2.setHorasDiariasDisponibleParaEntrenar(3);
		Maraton Registro = new Maraton();
		Registro.inscribir(p);
		Registro.inscribir(p2);
		ArrayList<Maratonista> ConMaximoTiempo = new ArrayList<Maratonista>();
		ConMaximoTiempo.add(p);
		assertEquals(ConMaximoTiempo,Registro.lesQueCorrenConVentaja());
	}
	@Test
	void NohayCorredoresConVentaja() {
		Maratonista p = new Maratonista ("Rodigo");
		p.setContactos(true);
		p.setHorasDiariasDisponibleParaEntrenar(8);
		Maratonista p2 = new Maratonista ("Martinez");
		p2.setContactos(false);
		p2.setHorasDiariasDisponibleParaEntrenar(3);
		Maraton Registro = new Maraton();
		Registro.inscribir(p);
		Registro.inscribir(p2);
		ArrayList<Maratonista> ConMaximoTiempo = new ArrayList<Maratonista>();
		assertEquals(ConMaximoTiempo,Registro.lesQueCorrenConVentaja());
	}
	
}
