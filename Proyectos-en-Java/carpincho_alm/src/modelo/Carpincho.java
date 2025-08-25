package modelo;

public class Carpincho {
	private int agradoPorMate;
	private Canasta canasta;
	
	public int cache() {
		return canasta.cache();
	}
	public int getAgradoPorMate() {
		return agradoPorMate;
	}

	public void setAgradoPorMate(int agradoPorMate) {
		this.agradoPorMate = agradoPorMate;
	}

	public Canasta getCanasta() {
		return canasta;
	}

	public void setCanasta(Canasta canasta) {
		this.canasta = canasta;
	}

}
