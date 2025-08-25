package modelo;

public class Categoria {

	private int id;
	private String descripcion;
	
	public Categoria(int id,String descripcion) {
		// TODO Auto-generated constructor stub
		this.descripcion=descripcion;
		this.id= id;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	
}
