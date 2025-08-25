package AliciaparteArray;
public class Personaje {
	private String nombre;
	private int locura;
	private int secretos;
	private int ubicacion;
	private final static int MAXIMO_LOCURA = 500;

	public Personaje(String nombre, int locura, int secretos, int ubicacion) {
		this.nombre = nombre;
		this.locura = locura;
		this.secretos = secretos;
		this.ubicacion = ubicacion;
	}

	public Personaje(String nombre, int locura) {
		this.nombre = nombre;
		setLocura(locura);
	}

	public Personaje(String nombre) {
		this.nombre = nombre;
	}

	public void embellecer(int x) {
		setLocura(this.locura + x);
		secretos -= 10;
	}

	public boolean enMaravillas() {
		return ubicacion < 0;
	}
	
	public boolean esLindo() {
		return locura > 0.75 * MAXIMO_LOCURA && enMaravillas();
	}
	
	public boolean esNormal() {
		return locura < 10 && secretos >= 500;
	}
	
	public int getLocura() {
		return locura;
	}

	public void setLocura(int locura) {
		if (locura <= MAXIMO_LOCURA) {
			this.locura = locura;
		} else {
			this.locura = MAXIMO_LOCURA;
		}
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public int getSecretos() {
		return secretos;
	}

	public void setSecretos(int secretos) {
		this.secretos = secretos;
	}

	public int getUbicacion() {
		return ubicacion;
	}

	public void setUbicacion(int ubicacion) {
		this.ubicacion = ubicacion;
	}
}
