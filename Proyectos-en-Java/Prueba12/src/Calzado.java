
public class Calzado {
	private int id;
	private int talle;
	private int precio;
	public Calzado() {
		
	}
	public Calzado(int id, int talle, int precio) {
		this.id= id;
		this.talle=talle;
		this.precio=precio;
	}
	public boolean esBarato() {
		return precio < 5000;
	}

	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public int getTalle() {
		return talle;
	}
	public void setTalle(int talle) {
		this.talle = talle;
	}
	public int getPrecio() {
		return precio;
	}
	public void setPrecio(int precio) {
		this.precio = precio;
	}

}
