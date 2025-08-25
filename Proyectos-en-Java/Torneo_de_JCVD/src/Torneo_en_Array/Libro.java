package Torneo_en_Array;

import java.util.ArrayList;

public class Libro {
	private ArrayList<Participantes> participantes = new ArrayList<Participantes>();
	public ArrayList<Participantes> getParticipantes() {
		return participantes;
	}

	public void setParticipantes(ArrayList<Participantes> participantes) {
		this.participantes = participantes;
	}
	
	public boolean hayUnJiuJitsu() {
		for (Participantes participante : participantes) {
			if (participante.esJiuJitsu()) {
				return true;
			}
		}
		return false;
	}

	public ArrayList<Participantes> laCantidadDeJiuJitsus() {
		ArrayList<Participantes> SonJiuJitsu = new ArrayList<Participantes>();
		for (Participantes participante : participantes) {
			if (participante.esJiuJitsu()) {
				SonJiuJitsu.add(participante);
			}
		}
		return SonJiuJitsu;
	}
	public ArrayList<Participantes> losChuckNorris() {
		ArrayList<Participantes> SonChuckNorris = new ArrayList<Participantes>();
		for (Participantes participante : participantes) {
			if (participante.esChuckNorris()) {
				SonChuckNorris.add(participante);
			}
		}
		return SonChuckNorris;
	}
	public void agregar(Participantes participantes) {
		this.participantes.add(participantes);
	}

	public int PersonajesJiuJitsu() {
		return laCantidadDeJiuJitsus().size();
	}
	public ArrayList<Participantes> SonInsectos() {
		ArrayList<Participantes> insectos = new ArrayList<Participantes>();
		for (Participantes participante : participantes) {
			if (participante.esInsecto()) {
				insectos.add(participante);
			}
		}
		return insectos;
	}

}
