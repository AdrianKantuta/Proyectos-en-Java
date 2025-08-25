package TorneoVandammedeotraforma;

public class Personaje {
	private String nombre;
	static private int Van_Damme = 20;
	private int fuerza;
	private String estilo;

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public static int getConstante_de_Van_Damme() {
		return Van_Damme;
	}

	public int getFuerza() {
		return fuerza;
	}

	public void setFuerza(int fuerza) {
		this.fuerza = fuerza;
	}

	public String getEstilo() {
		return estilo;
	}

	public void setEstilo(String estilo) {
		this.estilo = estilo;
	}

	public Personaje(String nombre, int fuerza, String estilo) {
		this.nombre = nombre;
		this.fuerza = fuerza;
		this.estilo = estilo;
	}

	public boolean esChuckNorris(int x) {
		return getFuerza() * getConstante_de_Van_Damme() > x;
	}

	public boolean esInsecto() {
		return getFuerza() < 500;
	}

	public boolean sabeJJ() {

		return "Jiujitsu".equalsIgnoreCase(estilo);
	}
}
