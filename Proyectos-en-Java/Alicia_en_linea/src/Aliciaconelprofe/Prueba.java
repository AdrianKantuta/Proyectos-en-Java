package Aliciaconelprofe;

public class Prueba {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// Caso de uso embellecer.
				Personaje alicia = new Personaje("Alicia", 72);
				alicia.setSecretos(500);
				alicia.embellecer(5);
				System.out.println(alicia.getLocura());
				System.out.println(alicia.getSecretos());
				// Caso de uso esNormal
				System.out.println(alicia.esNormal());
				
				// Caso de uso esLindo
				Personaje sombrerero = new Personaje("Sombrerero", 99, 1, -45);
				System.out.println(sombrerero.esLindo());
				
	}

}
