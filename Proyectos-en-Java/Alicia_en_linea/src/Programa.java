 
public class Programa {
	public static void main(String[] args) {
		Personaje unPersonaje = new Personaje();
		unPersonaje.nombre = "Emanuel";
		unPersonaje.locura = 6;
		unPersonaje.ubicacion = 20;
		unPersonaje.secretos= 600;
		unPersonaje.maximolocura= 100;	
		if (unPersonaje.esNormal()) {
			System.out.println("Es Normal");
		}
		if (unPersonaje.enMaravilla()) {
			System.out.println("esta en las Maravillas");
		}
		if (unPersonaje.esLindo()) {
			System.out.println("Es una persona Linda");
		}		
	}
}
