package modelo;

public class Operativas extends Materia {
	private int indice;
	private int duracion;
	public Operativas(){		
	}
	public Operativas(int indice, int duracion) {
		this.indice= indice;
		this.duracion= duracion;
	}
	public int puntaje() {
		return indice * duracion;
	}
	public int getIndice() {
		return indice;
	}
	public void setIndice(int indice) {
		this.indice = indice;
	}
	public int getDuracion() {
		return duracion;
	}
	public void setDuracion(int duracion) {
		this.duracion = duracion;
	}
}
