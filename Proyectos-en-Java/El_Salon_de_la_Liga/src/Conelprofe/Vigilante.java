package Conelprofe;

import java.util.ArrayList;

public class Vigilante {
	private String nombre;
	private float presupuesto;

	public Vigilante() {
	}

	public Vigilante(String nombre, float presupuesto) {
		this.nombre = nombre;
		this.presupuesto = presupuesto;
	}

	ArrayList<Asistente> As = new ArrayList<>();

	public ArrayList<Asistente> getAsistentes() {
		return As;
	}

	public void setAsistentes(ArrayList<Asistente> as) {
		As = as;
	}

	public void agregar(Asistente Asist) {
		this.As.add(Asist);
	}
 // mayor cantidad de asistentes
	public int cantAistentes() {
		return As.size();
	}
   //total a pagar 
	private ArrayList<Asistente> as = new ArrayList<>();
	public float salario() {
		float s = 0;
		for (Asistente asistente : as) {
			s = s + asistente.salario();
		}
		return s;
	}
// gana más de 60000 pesos
	public float masde60000() {
		int n = 0;
		for (Asistente as : As) {
			if (as.MasDe60mil()) {
				n++;
			}
		}
		return n;
	}
	//no lleguen a fin de mes 
	public boolean NolleganAlmes() {
		if (salario() > presupuesto) {
			return true;
		}
		return false;
	}
	public float  presupuestoparaVaquita() {
	return presupuesto - salario();
	}
	public float getPresupuesto() {
		return presupuesto;
	}

	public void setPresupuesto(float presupuesto) {
		this.presupuesto = presupuesto;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

}
