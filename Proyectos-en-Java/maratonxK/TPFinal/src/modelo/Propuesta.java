package modelo;

import java.sql.Date;



public class Propuesta {
	public static final int ESTADO_APROBADO = 1;
	public static final int ESTADO_PENDIENTE = 2;
	public static final int ESTADO_RECHAZADO = 3;
	private Date fecha;
	private String titulo;
	private int estado;
	private String origen;
	private String descripcion;
	private String motivacion;
	private String motivo;	
	private String descripcionCategoria;
	private String argumento;
	public Propuesta(String titulo, int estado, String origen, Date fecha, String descripcion,
			String motivacion, String motivo, String descripcionCategoria, String argumento) {
		// TODO Auto-generated constructor stub
		this.titulo = titulo;
		this.estado = estado;
		this.origen = origen;
		this.descripcionCategoria = descripcionCategoria;
		this.fecha = fecha;
		this.descripcion = descripcion;
		this.motivacion = motivacion;
		this.motivo = motivo;
		this.argumento= argumento;
	}
	public String getArgumento() {
		return argumento;
	}
	public void setArgumento(String argumento) {
		this.argumento = argumento;
	}
	public Propuesta(String titulo) {
		this.titulo = titulo;
	}
	public Propuesta() {
		// TODO Auto-generated constructor stub
	}
	public String getDescripcionCategoria() {
		return descripcionCategoria;
	}

	public void setdescripcionCategoria(String descripcionCategoria) {
		this.descripcionCategoria = descripcionCategoria;
	}

	public String getMotivo() {
		return motivo;
	}

	public void setMotivo(String motivo) {
		this.motivo = motivo;
	}
	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}
	public String getOrigen() {
		return origen;
	}

	public void setOrigen(String origen) {
		this.origen = origen;
	}
	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public String getMotivacion() {
		return motivacion;
	}

	public void setMotivacion(String motivacion) {
		this.motivacion = motivacion;
	}
	public int getEstado() {
		return estado;
	}
	public void setEstado(int estado) {
		this.estado = estado;
	}
	public Date getFecha() {

		return fecha;
	}
}
