package Clases;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Mate alicia = new  Mate ("Alicia", 8, 9);
		//Cebar
		alicia.Cebar(2);
		System.out.println(alicia.getAgua());
		// vaciar mate
		alicia.tomar();
		System.out.println(alicia.getAgua());
		//Lavado
		System.out.println(alicia.Lavado());
		
	}

}
