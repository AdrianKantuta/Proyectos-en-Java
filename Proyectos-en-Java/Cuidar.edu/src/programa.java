import java.util.ArrayList;
public class programa {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	
		Persona persona2 = new Persona("Gustabo", 11, 11111111,28);
		Persona persona3 = new Persona("Emanuel", 11, 22222222,41);
		Persona persona4 = new Persona("Martinez", 11, 33333333,25);
		Persona persona5 = new Persona("Marcos", 1, 44444444, 25);
		Persona persona6 = new Persona("Lis", 6, 55555555, 26);
		Persona persona7 = new Persona("Andrea", 15, 66666665,28);
		Persona persona8 = new Persona("Luz", 3, 77777777,38);
		Local farmaciaDelOeste = new Local("Farmacia Del Oeste", "farmacia");

		Comuna comuna = new Comuna();
		comuna.agregarPersona(persona2);
		comuna.agregarPersona(persona3);
		comuna.agregarPersona(persona4);
		comuna.agregarPersona(persona5);
		comuna.agregarPersona(persona6);
		comuna.agregarPersona(persona7);
		comuna.agregarPersona(persona8);
		ArrayList<Persona> listaDePersonanBuscandoElVirus = new ArrayList<Persona>();
		listaDePersonanBuscandoElVirus = comuna.personasBuscandoElVirus();

		if (listaDePersonanBuscandoElVirus.size() == 0) {
			System.out.println("No hay personas buscando al virus.");
		} else {
			for(Persona p : listaDePersonanBuscandoElVirus) {
				System.out.println(p.getNombre() + " esta buscando el virus");
			}
		}
	
		System.out.println("Se deben aislar " + comuna.cantidadDePersonasQueDebenAislarse() + " personas");
		

		System.out.println(comuna.personaQueSalioMasVeces() + " es la persona que mas veces salió");
		

		System.out.println(comuna.porcentajePersonasDniImprar() + "% de las personas tienen un DNI impar");
		
		System.out.println(farmaciaDelOeste.getNombre());

	}
}
