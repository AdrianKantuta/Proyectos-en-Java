package Conelprofe;

public class Asistente extends Vigilante {
	private String nombre;
	private float sueldobase;
	public Asistente() {
	}
	public Asistente(String nombre, float basico) {
		this.nombre = nombre;
		this.sueldobase = basico;
	}

	public float salario() {
		return sueldobase;
	}
	
	public float getBasico() {
		return sueldobase;
	}

	public void setBasico(float basico) {
		this.sueldobase = basico;
	}

	public boolean MasDe60mil() {
		return salario()>60000;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}	
}
