package modelo;

public class Gaucha extends Canasta {
	private int yerba;
	public Gaucha(int agua, int yerba) {
		super(agua);
		this.yerba = yerba;
	}
	public int getYerba() {
		return yerba;
	}

	public void setYerba(int yerba) {
		this.yerba = yerba;
	}

	@Override
	public int cache() {
		// TODO Auto-generated method stub
		return 100;
	}
	
}
