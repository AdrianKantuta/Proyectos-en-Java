import static org.junit.jupiter.api.Assertions.*;
import AliciaparteArray.Personaje;
import org.junit.jupiter.api.Test;
//el profe va a mandar por classroom
class PersonajeTest {

	// Pruebas del Metodo esLindo()
			@Test
			void elPersonajeEsLindoPorqueEstaEnMaravillaYTieneLaLinduraNecesaria() {
				Personaje p1 = new Personaje("Ariel", 499, 199, -1);
				assertEquals(true, p1.esLindo());
			}

			@Test
			void elPersonajeNoEsLindoPorqueTieneMenosLocuraDeLaNecesariaAunqueEsteEnMaravilla() {

				Personaje p1 = new Personaje("Ariel", 190, 199, -1);
				assertEquals(false, p1.esLindo());
			}

			@Test
			void elPersonajeNoesLindoPorqueNoEstaEnMaravillaAunqueTengaLaLinduraNecesaria() {

				Personaje p1 = new Personaje("Ariel", 499, 199, 1);
				assertEquals(false, p1.esLindo());
			}

			@Test
			void elPersonajeNoEsLindoPorqueNoTieneLaLinduraNecesariaYNoEstaEnMaravilla() {

				Personaje p1 = new Personaje("Ariel", 190, 199, 1);
				assertEquals(false, p1.esLindo());
			}

			@Test
			void elPersonajeNoEsLindoAunqueEsteEnMaravillaPeroTiene75PorcientoDeLocura() {

				Personaje p1 = new Personaje("Ariel", 75, 199, -1);
				assertEquals(false, p1.esLindo());
			}

			@Test
			void elPersonajeNoEsLindoPorqueNoEstaEnMaravillaPeroTiene75PorcientoDeLocura() {

				Personaje p1 = new Personaje("Ariel", 75, 199, 1);
				assertEquals(false, p1.esLindo());
			}

			// Pruebas del Metodo embellecer()
			@Test
			void embellecerElPersonajeTestSecretos() {

				Personaje p1 = new Personaje("Ariel", 75, 199, -1);
				p1.embellecer(10);
				assertEquals(189, p1.getSecretos());
			}

			@Test
			void embellecerElPersonajeTestLocura() {

				Personaje p1 = new Personaje("Ariel", 75, 199, -1);
				int aumentarLocura = 10;
				p1.embellecer(aumentarLocura);
				assertEquals(75 + aumentarLocura, p1.getLocura());
			}

			// PRuebas del Metodo esMaravilla()
			@Test
			void elPersonajeEstaEnMaravilla() {
				Personaje p1 = new Personaje("Ariel", 75, 199, -1);
				assertEquals(true, p1.enMaravillas());
			}

			@Test
			void elPersonajeNoEstaEnMaravilla() {

				Personaje p1 = new Personaje("Ariel", 75, 199, 1);
				assertEquals(false, p1.enMaravillas());

			}

			//Pruebas del Metodo esMaravilla()
			@Test
			void elPersonajeEsNormalPorqueTieneMenosDe10LocuraYMasDe500Secretos() {
				Personaje p1 = new Personaje("Ariel", 9, 600, 1);
				assertEquals(true, p1.esNormal());
			}

			@Test
			void elPersonajeNoEsNormalPorqueTieneMasDe10LocurasAunqueTieneMenosDe500Secretos() {
				Personaje p1 = new Personaje("Ariel", 15, 199, 1);
				assertEquals(false, p1.esNormal());
			}

			@Test
			void elPersonajeNoEsNormalPorqueTieneMasDe10LocuraAunqueTieneMasDe500Secretos() {
			
				Personaje p1 = new Personaje("Ariel", 15, 600, 1);
				assertEquals(false, p1.esNormal());
			}

			@Test
			void elPersonajeEsNormalPorqueTieneMenosDe10LocuraY500Secretos() {
				Personaje p1 = new Personaje("Ariel", 9, 500, 1);
				assertEquals(true, p1.esNormal());
			}

			@Test
			void elPersonajeNoEsNormalPorqueTiene10LocuraY500Secretos() {
				Personaje p1 = new Personaje("Ariel", 10, 500, 1);
				assertEquals(false, p1.esNormal());
			}

			@Test
			void elPersonajeNoEsNormalPorqueTiene10LocuraYMenosDe500Secretos() {
				Personaje p1 = new Personaje("Ariel", 10, 500, 1);
				assertEquals(false, p1.esNormal());
			}

}
