package modelo;

public abstract class Canasta {
	private int agua;

	public Canasta() {
	}

	public Canasta(int agua) {
		this.agua = agua;
	}

	public int getAgua() {
		return agua;
	}

	public void setAgua(int agua) {
		this.agua = agua;
	}

	public abstract int cache();

}
