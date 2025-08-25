package AliciaparteArray;

import java.util.ArrayList;

public class Programa {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Personaje alicia = new Personaje("Alicia", 7, 600, -77);
		Personaje Macri = new Personaje("Macrismo", 10, 400, -77);
		Personaje gato = new Personaje("Gato", 99, 1, -45);

		Libro l1 = new Libro();
		l1.agragar(alicia);
		l1.agragar(gato);
		l1.agragar(Macri);

		System.out.println(l1.almenosunpersonajeNormal());

		ArrayList<Personaje> lindos = l1.sonLindos();

		for (Personaje personaje : lindos) {
			System.out.println(personaje.getNombre() + " es lindo");
		}
		System.out.println(l1.PersonajeEnMarabilla());
		//System.out.println(l1.MayorLocura().getNombre());
		System.out.println(l1.Maspersonajeslindos());
	}

}
