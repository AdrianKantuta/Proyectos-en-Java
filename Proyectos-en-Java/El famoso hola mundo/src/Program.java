public class Program {

	public static void main(String[] args) {
		Entero unNumeroEntero = new Entero();
		unNumeroEntero.numero = 2;
		if (unNumeroEntero.esPositivo()) {
			System.out.println("Es positivo");
		}
		if (unNumeroEntero.esPar()) {
			System.out.println("Es par");
		}
		if (unNumeroEntero.esImpar()) {
			System.out.println("Es Impar");
		}
		Entero otroNumeroEntero = new Entero();
		otroNumeroEntero.numero = 19;
		if (otroNumeroEntero.esPositivo()) {
			System.out.println("Es positivo");
		} else {
			System.out.println("Es negativo");
		}
		if (otroNumeroEntero.esPar()) {
			System.out.println("Es par");
		}
		if (otroNumeroEntero.esImpar()) {
			System.out.println("Es Impar");
		}
		System.out.println();}
	}

