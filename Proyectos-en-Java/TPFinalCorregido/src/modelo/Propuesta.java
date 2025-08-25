package modelo;

import java.sql.Date;



public class Propuesta {
	private static final String ESTADO_APROBADO = "aprobado";
	private static final String ESTADO_PENDIENTE = "pendiente";
	private static final String ESTADO_RECHAZADO = "rechazado";
	private Date fecha;
	private String titulo;
	private String estado;
	private String origen;
	private String descripcion;
	private String motivacion;
	private String motivo;	
	private int id;
	private String descripcionCategoria;
	public Propuesta(String titulo, String estado, String origen, Date fecha, String descripcion,
			String motivacion, String motivo, String descripcionCategoria) {
		// TODO Auto-generated constructor stub
		this.titulo = titulo;
		this.estado = estado;
		this.origen = origen;
		this.descripcionCategoria = descripcionCategoria;
		this.fecha = fecha;
		this.descripcion = descripcion;
		this.motivacion = motivacion;
		this.motivo = motivo;
	}
	public Propuesta(String estado) {
		this.estado = estado;
	}
	public String getDescripcionCategoria() {
		return descripcionCategoria;
	}

	public void setdescripcionCategoria(String descripcionCategoria) {
		this.descripcionCategoria = descripcionCategoria;
	}

	public Propuesta(String titulo, int id) {
		this.titulo = titulo;
		this.id = id;
	}
	public Propuesta() {
		// TODO Auto-generated constructor stub
	}
	public String getMotivo() {
		return motivo;
	}

	public void setMotivo(String motivo) {
		this.motivo = motivo;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getOrigen() {
		return origen;
	}

	public void setOrigen(String origen) {
		this.origen = origen;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public Date getFecha() {
		return fecha;
	}

	public void setFecha(Date fecha) {
		this.fecha = fecha;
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

	public void cambiarEstado(String estado) {
		this.estado = estado;
	}

	public static String getEstadoaprobrado() {
		return ESTADO_APROBADO;
	}

	public static String getEstadopendiente() {
		return ESTADO_PENDIENTE;
	}

	public static String getEstadorechazado() {
		return ESTADO_RECHAZADO;
	}

	public String getEstado() {
		return estado;
	}
}
