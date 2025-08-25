
public class Caballeros {
	private String nombre;
	private int maldad;
	private int años;
	private int añosLuz;
	public Caballeros(String nombre, int maldad, int años , int añosLuz) {
		this.nombre = nombre;
		this.maldad = maldad;
		this.años = años;
		this.añosLuz= añosLuz;
	}
	public boolean PosibleHades() {
		return maldad >= maldad ;
	}
	
	public boolean CaballeroPrecoces() {
		return años < 12;
	}

	public boolean CercaDelSol() {
		return añosLuz > 1000000;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public int getMaldad() {
		return maldad;
	}

	public void setMaldad(int maldad) {
		this.maldad = maldad;
	}

	public int getAños() {
		return años;
	}

	public void setAños(int años) {
		this.años = años;
	}
	public int getAñosLuz() {
		return añosLuz;
	}

	public void setAñosLuz(int añosLuz) {
		this.añosLuz = añosLuz;
	}

}
