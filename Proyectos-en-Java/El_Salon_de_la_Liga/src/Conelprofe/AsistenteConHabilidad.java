package Conelprofe;

public class AsistenteConHabilidad extends Asistente {

	private String habilidad;
	
	public AsistenteConHabilidad() {
	}
	public AsistenteConHabilidad(String habilidad) {
		this.habilidad = habilidad;
	}
	
	public float salario() {
		return getBasico()*1.2f;
	}
	public String getHabilidad() {
		return habilidad;
	}
	public void setHabilidad(String habilidad) {
		this.habilidad = habilidad;
	}
	
}
