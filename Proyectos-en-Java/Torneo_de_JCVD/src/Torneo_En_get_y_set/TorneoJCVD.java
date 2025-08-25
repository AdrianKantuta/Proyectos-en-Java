package Torneo_En_get_y_set;

public class TorneoJCVD {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Participantes Jhon = new Participantes("Jhon", 20, 400); 
		Jhon.getFuerza();
		Jhon.dormir();
		Jhon.getEnergia();
		Jhon.getNombre();
		Jhon.esChuckNorris(10);
		Jhon.esInsecto();
		Jhon.dormir();
		Jhon.Entrenar(2);
		if (Jhon.esChuckNorris(10)) {
			System.out.println("le gana " + Jhon.getNombre());
		} else {
			System.out.println("no le gana "+ Jhon.getNombre());
		}

		if (Jhon.esInsecto()) {
			System.out.println("Poca fuerza " + Jhon.getNombre());
		} else {
			System.out.println("Mucha fuerza " + Jhon.getNombre());
		}
	
		
	}

}
