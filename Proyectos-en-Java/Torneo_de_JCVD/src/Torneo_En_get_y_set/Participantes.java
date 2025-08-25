package Torneo_En_get_y_set;

public class Participantes {
	private String nombre;
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	private int energia;
	private float fuerza;
	final static float VanDamme = 10;
	public boolean esChuckNorris(float variable) {
		return (fuerza * VanDamme) > variable && energia > 15;
	}
	public Participantes(String nombre, int energia, float fuerza) {
	this.nombre = nombre;
	this.energia = energia;
	this.fuerza = fuerza;
	}
	boolean esInsecto() {
		return fuerza < 500;
	}
	void dormir() {
		energia += 20;
	}

	void Entrenar(int hora) {
		fuerza *= (0.5 * hora);
		energia -= 20;
	}
	public int getEnergia() {
		return energia;
	}
	public void setEnergia(int energia) {
		this.energia = energia;
	}
	public float getFuerza() {
		return fuerza;
	}
	public void setFuerza(float fuerza) {
		this.fuerza = fuerza;
	}
	
}
