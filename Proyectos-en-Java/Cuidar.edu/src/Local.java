
public class Local {
	String nombre;
	String rubro;

	Local(String nombre, String rubro) {
		this.nombre = nombre;
		this.rubro = rubro;
	}

	public boolean esEsencial() {
		if ((rubro=="alimmentacion") || (rubro=="farmacia")) {
			return true;
		} else {
			return false;
		}
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getRubro() {
		return rubro;
	}

	public void setRubro(String rubro) {
		this.rubro = rubro;
	}

}
