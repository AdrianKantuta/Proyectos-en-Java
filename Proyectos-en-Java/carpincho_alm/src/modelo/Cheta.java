package modelo;

public class Cheta extends Canasta {
	private int jamon;

	public Cheta(int agua, int jamon) {
		super(agua);
		this.jamon= jamon;
	}

	public int getJamon() {
		return jamon;
	}

	public void setJamon(int jamon) {
		this.jamon = jamon;
	}

	@Override
	public int cache() {
		int cache = 100 - getAgua() * this.jamon;
		return cache < 0 ? 0: cache;
	}

}
