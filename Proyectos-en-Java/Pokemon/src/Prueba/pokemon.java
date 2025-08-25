package Prueba;

public class pokemon {
	 private  String Apodo;
	 private static int niveldeVenganza;   
	    public String getApodo() {
			return Apodo;
		}
		public void setApodo(String apodo) {
			Apodo = apodo;
		}
		
		public boolean esPeligroso() {
	    	return niveldeVenganza > 100;
	    }
		public static int getNiveldeVenganza() {
			return niveldeVenganza;
		}
		public void setNiveldeVenganza(int niveldeVenganza) {
			this.niveldeVenganza = niveldeVenganza;
		}
	
}
