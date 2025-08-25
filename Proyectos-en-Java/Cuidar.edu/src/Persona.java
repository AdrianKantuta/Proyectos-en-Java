public class Persona {
	private int salidas;
    private int dni;
    private int temperatura;
    private String nombre;
    Persona(String nombre, int salidas, int dni, int temperatura){
    	this.nombre= nombre;
    	this.salidas = salidas;
    	this.dni = dni;	
    	this.temperatura = temperatura;
    }
    
    
   void salir() {
	   salidas +=1; 
   }
    
    boolean meAislo() {
    	if(getTemperatura() >37) {
    		return true;
    	}
    	else {
    		return false;
    	}
    }
    
    boolean estoyBuscandoAlVirus() {
    	if (salidas>10) {
    		return true;
    	}
    	else {
    		return false;
    	}
    	
    }
    
    boolean puedoSalirAComprar(Local farmaciaDelOeste, double temperatura, int dia) {
    	if((farmaciaDelOeste.esEsencial()==true) && (meAislo()==false)){
    		return true;
    	}
    	else {
    		if((dni%2==0)&&(dia%2==0)){
    			return true;
    		}
    		else {
    			return false;
    		}
    	}
    }
    
	public int getTemperatura() {
		return temperatura;
	}


	public void setTemperatura(int temperatura) {
		this.temperatura = temperatura;
	}

	public int getSalidas() {
		return salidas;
	}
	public void setSalidas(int salidas) {
		this.salidas = salidas;
	}
	public int getDni() {
		return dni;
	}
	public void setDni(int dni) {
		this.dni = dni;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
}
