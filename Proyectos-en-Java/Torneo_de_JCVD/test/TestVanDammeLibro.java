import TorneoVandammedeotraforma.Torneo;
import TorneoVandammedeotraforma.Personaje;
import java.util.ArrayList;
import org.junit.jupiter.api.Test;

class TestVanDammeLibro {
	//TestChuckNorris
	@Test
	void HayunChuckNorris() {
		Personaje p = new Personaje("Jhon", 20, "");
		Personaje p2= new Personaje("Rocky", 90, " ");
		ArrayList<Personaje> UnChuckNorris = new ArrayList<Personaje>();
		Torneo L1 = new Torneo(UnChuckNorris);
		L1.agregar(p);
		L1.agregar(p2);
		
	}

}
