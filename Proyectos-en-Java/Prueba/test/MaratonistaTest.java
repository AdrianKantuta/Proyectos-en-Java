import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;
import org.junit.jupiter.api.Test;
import modelo.Maraton;
import modelo.Maratonista;

class MaratonistaTest {

	@Test
	void LosQueCorrenConVentaja() {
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
	@Test
	void TodosCorrenConVentajade100() {
		Maratonista p = new Maratonista ("Rodigo");
		p.setContactos(true);
		p.setHorasDiariasDisponibleParaEntrenar(100);
		Maratonista p2 = new Maratonista ("Martinez");
		p2.setContactos(true);
		p2.setHorasDiariasDisponibleParaEntrenar(100);
		Maraton Registro = new Maraton();
		Registro.inscribir(p);
		Registro.inscribir(p2);
		ArrayList<Maratonista> TienenVentajas = new ArrayList<Maratonista>();
		TienenVentajas.add(p);
		TienenVentajas.add(p2);
		assertEquals(TienenVentajas,Registro.lesQueCorrenConVentaja());
	}
	@Test
	void Los2tienen50deHora() {
		Maratonista p = new Maratonista ("Rodigo");
		p.setContactos(true);
		p.setHorasDiariasDisponibleParaEntrenar(50);
		Maratonista p2 = new Maratonista ("Martinez");
		p2.setContactos(true);
		p2.setHorasDiariasDisponibleParaEntrenar(50);
		Maraton Registro = new Maraton();
		Registro.inscribir(p);
		Registro.inscribir(p2);
		ArrayList<Maratonista> TienenVentajas = new ArrayList<Maratonista>();
		TienenVentajas.add(p);
		TienenVentajas.add(p2);
		assertEquals(TienenVentajas,Registro.lesQueCorrenConVentaja());
	}
	@Test
	void TieneVentajaCon50deHora() {
		Maratonista p = new Maratonista ("Rodigo");
		p.setContactos(true);
		p.setHorasDiariasDisponibleParaEntrenar(50);
		Maraton Registro = new Maraton();
		Registro.inscribir(p);
		ArrayList<Maratonista> TienenVentajas = new ArrayList<Maratonista>();
		TienenVentajas.add(p);
		assertEquals(TienenVentajas,Registro.lesQueCorrenConVentaja());
	}
}
