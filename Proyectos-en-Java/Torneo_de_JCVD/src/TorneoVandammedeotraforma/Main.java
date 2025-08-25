package TorneoVandammedeotraforma;

import java.util.ArrayList;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Personaje contrincante1 = new Personaje("Pedro", 10, "JiuJitsu");
		Personaje contrincante2 = new Personaje("Agus", 600, "JiuJitsu");

		ArrayList<Personaje> Contrincantes = new ArrayList<Personaje>();
		Contrincantes.add(contrincante1);
		Contrincantes.add(contrincante2);

		Torneo torneo_Van_Damme = new Torneo(Contrincantes);

		System.out.println(contrincante1.esChuckNorris(20));

		for (Personaje insectos : torneo_Van_Damme.insectos()) {

			System.out.println(insectos.getNombre());
		}

		System.out.println(torneo_Van_Damme.hayUnJiuJitsu());

		System.out.println(torneo_Van_Damme.laCantidadDeJiuJitsus());

	}

}
