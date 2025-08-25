package modelo;

public class Vikingo {
	private int empatia;
	public int getEmpatia() {
		return empatia;
	}
	public void setEmpatia(int empatia) {
		this.empatia = empatia;
	}
	private int peso;
	private int edad;
	private int capacidad;
	
	public Vikingo(){	
	}
	public Vikingo(int peso, int edad, int capacidad)
	{
		this.capacidad=capacidad;
		this.edad= edad;
		this.peso= peso;
	}
	public int EmpatiaVikingo() {
		return empatia;
	}
	public int getPeso() {
		return peso;
	}
	public void setPeso(int peso) {
		this.peso = peso;
	}
	public int getEdad() {
		return edad;
	}
	public void setEdad(int edad) {
		this.edad = edad;
	}
	public int getCapacidad() {
		return capacidad;
	}
	public void setCapacidad(int capacidad) {
		this.capacidad = capacidad;
	}
}
