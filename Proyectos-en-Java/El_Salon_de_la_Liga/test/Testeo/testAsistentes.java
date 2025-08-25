package Testeo;
import Conelprofe.Asistente;
import Conelprofe.AsistenteConHabilidad;
import Conelprofe.Salon;
import Conelprofe.Vigilante;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class testAsistentes {

	@Test
	void Hayunoqueganamasde60mil() {
		Asistente as1 = new Asistente("Ale", 70000);
		Asistente as2 = new Asistente("Rod", 50000);
		assertEquals(true, as1.MasDe60mil() );
	}
	@Test
	void VigilanteconmasAsistente() {
		Vigilante vi1 = new Vigilante("Anto", 65000);
		
	}
	@Test
	void NollegaConelfindemes() {
		Asistente as1 = new Asistente("Ale", 70000);
		Asistente as2 = new Asistente("Rod", 50000);
		assertEquals(true, as1.MasDe60mil() );
	}
	@Test
	void UnonoAlcanzaelfindemes() {
		Asistente as1 = new Asistente("Ale", 70000);
		Asistente as2 = new Asistente("Rod", 50000);
		assertEquals(true, as1.MasDe60mil() );
	}
	@Test
	void Los2quegananmasde60mil() {
		Asistente as1 = new Asistente("Ale", 70000);
		Asistente as2 = new Asistente("Rod", 50000);
		assertEquals(true, as1.MasDe60mil() );
	}
	

}
