
public class Personaje {
	String nombre;
	int locura;
	int secretos;
	int ubicacion;
	int maximolocura;
	void Embellecer(int x) {
		locura += x;
		secretos += 10;
	}

	boolean enMaravilla() {
	return ubicacion < 0;
	}

	boolean esLindo() {
		return locura > maximolocura*75/100 && ubicacion < 0;
	}

	boolean esNormal() {
		return locura < 10 && secretos > 500;
	}

}