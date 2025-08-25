package repaso;

public class Persona {
	private int cantidad_alimento;
	private final static int Limite = 100;
	private int estomago;

	public Persona(int cantidad_alimento, int estomago) {
		this.cantidad_alimento= cantidad_alimento;
		setEstomago(estomago);
	}
	public int getCantidadalimento() {
		return cantidad_alimento;
	}

	public void setCantidadalimento(int cantidadalimento) {
		this.cantidad_alimento = cantidadalimento;
	}

	public int getEstomago() {
		return estomago;
	}

	public void setEstomago(int estomago) {
		if (estomago <= Limite) {
			this.estomago = estomago;
		} else {
			this.estomago = Limite;
		}
	}

	public boolean comer(int i) {
		return i == Limite;
	}

	public boolean Estalleno() {
		return estomago > 0.9 * Limite;
	}

	public boolean crecer() {
		return cantidad_alimento
	}

}
