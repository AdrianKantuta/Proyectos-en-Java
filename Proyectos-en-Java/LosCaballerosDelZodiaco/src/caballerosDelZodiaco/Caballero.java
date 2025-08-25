package caballerosDelZodiaco;

public class Caballero {

	private String nombre;
	private int edad;
	private int maldad;
	private Constelacion constelacionAsociada;

	public Caballero(String nombre, int edad, int maldad, Constelacion constelacionAsociada) {
		this.nombre = nombre;
		this.edad= edad;
		this.maldad = maldad;
		this.constelacionAsociada = constelacionAsociada;
	}

	public Caballero(Constelacion constelacionAsociada) {
		this.constelacionAsociada = constelacionAsociada;
	}

	public Caballero(int edad) {
		this.edad = edad;
	}

	public Caballero(Constelacion constelacionAsociada, int edad) {
		this.constelacionAsociada = constelacionAsociada;
		this.edad = edad;
	}

	public boolean esOro() {
		if (constelacionAsociada.isBandaCeleste() == true) {
			return true;
		} else {
			return false;
		}
	}

	public boolean esPrecoz() {
		if (edad < 12) {
			return true;
		} else {
			return false;
		}

	}

	public boolean esPoderoso() {
		if ((esOro() == true) && (esPrecoz() == true)) {
			return true;
		} else {
			return false;
		}
	}

	public final String getNombre() {
		return nombre;
	}

	public final void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public int getEdad() {
		return edad;
	}

	public void setEdad(int edad) {
		this.edad = edad;
	}

	public int getMaldad() {
		return maldad;
	}

	public void setMaldad(int maldad) {
		this.maldad = maldad;
	}
	public final Constelacion getConstelacionAsociada() {
		return constelacionAsociada;
	}

	public final void setConstelacionAsociada(Constelacion constelacionAsociada) {
		this.constelacionAsociada = constelacionAsociada;
	}
	
/*
	public final int getEdadALaQueSeHizoCaballero() {
		return edadALaQueSeHizoCaballero;
	}

	public final void setEdadALaQueSeHizoCaballero(int edadALaQueSeHizoCaballero) {
		this.edadALaQueSeHizoCaballero = edadALaQueSeHizoCaballero;
	}

	public final int getNivelDeMaldadEncubierta() {
		return nivelDeMaldadEncubierta;
	}

	public final void setNivelDeMaldadEncubierta(int nivelDeMaldadEncubierta) {
		this.nivelDeMaldadEncubierta = nivelDeMaldadEncubierta;
	}

	public final Constelacion getConstelacionAsociada() {
		return constelacionAsociada;
	}

	public final void setConstelacionAsociada(Constelacion constelacionAsociada) {
		this.constelacionAsociada = constelacionAsociada;
	}
	*/

	
}
