
public class TorneoJCVD {
	public static void main(String[] args) {
		Participantes Rocky = new Participantes();
		Rocky.nombre = "Rocky";
		Rocky.energia = 15;
		Rocky.fuerza = 400;
		Rocky.esChuckNorris(10);
		Rocky.esInsecto();
		Rocky.dormir();
		Rocky.Entrenar(2);

		if (Rocky.esChuckNorris(10)) {
			System.out.println("le gana");
		} else {
			System.out.println("no le gana");
		}

		if (Rocky.esInsecto()) {
			System.out.println("Poca fuerza");
		} else {
			System.out.println("Mucha fuerza");
		}
	}
}
