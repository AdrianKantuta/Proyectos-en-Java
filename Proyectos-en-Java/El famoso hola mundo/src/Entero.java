
public class Entero {
	
	int numero;
	
	boolean esPositivo() {
		if (numero > 0) {
			return true;
		} else {
			return false;
		}
		
	}

	boolean esPar() {
		return numero % 2 == 0;
	}

	boolean esImpar() {
		return !esPar();
	}
}
