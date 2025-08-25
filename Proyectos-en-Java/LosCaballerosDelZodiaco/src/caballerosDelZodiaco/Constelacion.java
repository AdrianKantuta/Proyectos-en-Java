package caballerosDelZodiaco;


public class Constelacion {

	private String nombre;
	private boolean bandaCeleste;
	private int distanciaAlsol;
	private static final int DISTANCIA_MINIMA_PARA_ESTAR_CERCANA_AL_SOL = 1000000000;
	
	
	public Constelacion(String nombre, boolean bandaCeleste, int distanciaAlSol) {
		this.nombre = nombre;
		this.bandaCeleste = bandaCeleste;
		this.distanciaAlsol = distanciaAlSol;
	}
	public Constelacion(boolean bandaCeleste) {
		this.bandaCeleste = bandaCeleste;
	}
	public Constelacion(int distanciaAlsol) {
		this.distanciaAlsol = distanciaAlsol;
	}

	public boolean estaCercanaAlSol() {
		if(distanciaAlsol<DISTANCIA_MINIMA_PARA_ESTAR_CERCANA_AL_SOL) {
			return true;
		}
		else {
			return false;
		}
	}
	
	public boolean isBandaCeleste(){
		return bandaCeleste;
	}

	public void setBandaCeleste(boolean bandaCeleste) {
		this.bandaCeleste = bandaCeleste;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public int getDistanciaAlsol() {
		return distanciaAlsol;
	}
	public void setDistanciaAlsol(int distanciaAlsol) {
		this.distanciaAlsol = distanciaAlsol;
	}
	public static final int getDistanciaMinimaParaEstarCercanaAlSol() {
		return DISTANCIA_MINIMA_PARA_ESTAR_CERCANA_AL_SOL;
	}
	
}
