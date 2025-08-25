 public class Participantes {
	String nombre;
	int energia;
	int constante = 10;
	float fuerza;
	boolean esInsecto() {
		return fuerza < 500;
	}

	boolean esChuckNorris(int i) {
		return fuerza * constante > i && energia > 15;
	}

	void dormir() {
		energia += 20;
	}

	void Entrenar(int hora) {
		fuerza *= (0.5 * hora);
		energia -= 20;
	}
}
