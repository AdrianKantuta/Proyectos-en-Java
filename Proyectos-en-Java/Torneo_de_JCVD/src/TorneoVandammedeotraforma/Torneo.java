package TorneoVandammedeotraforma;
import java.util.ArrayList;
public class Torneo {
	private ArrayList<Personaje> personajes;

	public ArrayList<Personaje> getPersonajes() {
		return personajes;
	}

	public void setPersonajes(ArrayList<Personaje> personajes) {
		this.personajes = personajes;
	}

	public Torneo(ArrayList<Personaje> personajes) {
		this.personajes = personajes;
	}

	public void agregar(Personaje personaje) {
		this.personajes.add(personaje);
	}

	public ArrayList<Personaje> insectos() {
		ArrayList<Personaje> insectos = new ArrayList<Personaje>();
		for (Personaje personaje : personajes) {
			if (personaje.esInsecto()) {
				insectos.add(personaje);
			}
		}
		return insectos;
	}

	public ArrayList<Personaje> losChuckNorris(int x) {
		ArrayList<Personaje> chuckNorris = new ArrayList<Personaje>();

		for (Personaje personaje : personajes) {
			if (personaje.esChuckNorris(x)) {
				chuckNorris.add(personaje);
			}
		}
		return chuckNorris;
	}

	public boolean hayUnJiuJitsu() {

		for (Personaje personaje : personajes) {
			if (personaje.getEstilo().contains("JiuJitsu")) {
				return true;
			}
		}
		return false;
	}

	public int laCantidadDeJiuJitsus() {
		int cont = 0;
		for (Personaje personaje : personajes) {
			if (personaje.sabeJJ()) {
				cont++;
			}
		}
		return cont;
	}
}
