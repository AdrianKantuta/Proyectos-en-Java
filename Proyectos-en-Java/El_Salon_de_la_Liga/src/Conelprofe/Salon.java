package Conelprofe;

import java.util.ArrayList;

public class Salon {
	ArrayList<Vigilante> vs = new ArrayList<>();
	
	public ArrayList<Vigilante> getV1() {
		return vs; 
	}

	public void setV1(ArrayList<Vigilante> v1) {
		this.vs = v1;
	}
	public void agregar(Vigilante vigilantes) {
		this.vs.add(vigilantes);
	}
	public Vigilante vigilanteConMasAsistentes() {
		Vigilante v = null;
		for (Vigilante vigilante : vs) {
			if (v.cantAistentes() > vigilante.cantAistentes()) {
				v = vigilante;
			}
		}
		return v;
	}
	//los superheroess que no llegan a fin de mes
		public ArrayList<Vigilante> losQueNoLleganAFinDeMes(){
			ArrayList<Vigilante> noLlegan= new ArrayList<Vigilante>();
			for (Vigilante vigilante : vs) {
				if (vigilante.NolleganAlmes()) {
					noLlegan.add(vigilante);
				}
			}
			return noLlegan;
		}
		//la cantidad de asistentes que ganan mas de 60000
		public float LosMas60000() {
			float v=0;
			for (Vigilante vigilante : vs) {
				v= v+vigilante.masde60000();
			}
			return v;
		}
		//presupuesto total de insumos
		public float totalInsumos() {
			float i=0;
			for (Vigilante vigilante : vs) {
				i= i+vigilante.presupuestoparaVaquita();
			}
			return i;
		}
}
