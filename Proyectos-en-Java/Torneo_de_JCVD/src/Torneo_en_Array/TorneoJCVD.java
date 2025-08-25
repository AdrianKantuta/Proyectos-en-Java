package Torneo_en_Array;

import java.util.ArrayList;

public class TorneoJCVD {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Participantes Jhon = new Participantes("Jhon", 20, 200);
		Participantes Rocky = new Participantes("Rocky", 90, 500);
		Participantes Leonel = new Participantes("Leonel", 70, 700);

		Libro l1 = new Libro();
		l1.agregar(Jhon);
		l1.agregar(Rocky);
		l1.agregar(Leonel);

		System.out.println(l1.hayUnJiuJitsu());
		System.out.println(l1.PersonajesJiuJitsu());
		ArrayList<Participantes> Chuck = l1.losChuckNorris();
		for (Participantes participante : Chuck) {
			System.out.println(participante.getNombre() + " podria ganarle a Jean Claude");
		}
		ArrayList<Participantes> Insecto = l1.SonInsectos();
		for (Participantes participante : Insecto) {
			System.out.println(participante.getNombre() + " es un insecto");
		}
	}
}
