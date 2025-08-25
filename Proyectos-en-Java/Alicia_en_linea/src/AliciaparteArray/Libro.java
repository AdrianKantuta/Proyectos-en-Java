package AliciaparteArray;

import java.util.ArrayList;

public class Libro {

	private ArrayList<Personaje> personajes = new ArrayList<Personaje>();

	public ArrayList<Personaje> getPersonajes() {
		return personajes;
	}

	public void setPersonajes(ArrayList<Personaje> personajes) {
		this.personajes = personajes;
	}

	public boolean almenosunpersonajeNormal() {
		for (Personaje personaje : personajes) {
			if (personaje.esNormal()) {
				return true;
			}
		}
		return false;
	}

	public ArrayList<Personaje> enMarabilla() {
		ArrayList<Personaje> enMarabilla = new ArrayList<Personaje>();
		for (Personaje personaje : personajes) {
			if (personaje.enMaravillas()) {
				enMarabilla.add(personaje);
			}
		}
		return enMarabilla;
	}

	public ArrayList<Personaje> sonLindos() {
		ArrayList<Personaje> lindos = new ArrayList<Personaje>();
		for (Personaje personaje : personajes) {
			if (personaje.esLindo()) {
				lindos.add(personaje);
			}
		}
		return lindos;
	}

	public void agragar(Personaje personaje) {
		this.personajes.add(personaje);
	}

	public int PersonajeEnMarabilla() {
		return enMarabilla().size();
	}

	public Personaje mayorCantidadDeLocura() {
		Personaje personajeElegido = this.personajes.get(0);
		for (Personaje p : personajes) {
			if (p.getLocura() > personajeElegido.getLocura()) {
				personajeElegido = p;
				
			}
		}
		return personajeElegido;
	}

	public ArrayList<Personaje> sonNormales() {
		ArrayList<Personaje> normales = new ArrayList<Personaje>();
		for (Personaje personaje : personajes) {
			if (personaje.esNormal()) {
				normales.add(personaje);
			}
		}
		return normales;
	}

	public boolean Maspersonajeslindos() {
		if (sonLindos().size() > sonNormales().size()) {

			return true;
		} else {
			return false;
		}

	}
}
