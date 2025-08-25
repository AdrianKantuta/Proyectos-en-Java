package modelo;

public class Estudiante {
	private String nombre;
	private int añoIngresa;
	private boolean regularidad;
	private boolean trabaja;
	public Estudiante(int añoIngresa, boolean regularidad, boolean trabaja) {
		this.añoIngresa= añoIngresa;
		this.regularidad= regularidad;
		this.trabaja =trabaja;
	}
	public boolean masde10añosytrabaja() {
		if (añoIngresa>10 && trabaja == true ) {
			return true;
		}
		else {return false;}
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public int getAñoIngresa() {
		return añoIngresa;
	}
	public void setAñoIngresa(int añoIngresa) {
		this.añoIngresa = añoIngresa;
	}
	public boolean isRegularidad() {
		return regularidad;
	}
	public void setRegularidad(boolean regularidad) {
		this.regularidad = regularidad;
	}
	public boolean isTrabaja() {
		return trabaja;
	}
	public void setTrabaja(boolean trabaja) {
		this.trabaja = trabaja;
	}
	
	
}
