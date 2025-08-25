package Torneo_en_Array;

public class Participantes {
	private String nombre;
	private int energia;
	private float fuerza;
	final static float VanDamme = 10;
	public boolean esInsecto() {
		return fuerza < 500;
	}
	public boolean esChuckNorris() {
		return (fuerza * VanDamme) > 2000 && energia > 15;
	}
	// Es JiuJitsu si tiene 600 de fuerza y 70 de energia 
	public boolean esJiuJitsu() {
		return energia >= 70 && fuerza >= 600; 
	}
	public Participantes(String nombre, int energia, float fuerza) {
		this.nombre = nombre;
		this.energia = energia;
		this.fuerza = fuerza;
	}
	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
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
