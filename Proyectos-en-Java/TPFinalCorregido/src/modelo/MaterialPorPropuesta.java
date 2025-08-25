package modelo;

import java.util.ArrayList;

public class MaterialPorPropuesta extends Material {
private static final String TIPO = "propuesta";
	public MaterialPorPropuesta() {
		
	}
	public MaterialPorPropuesta(String titulo, String descripcion, String fuente, String enlace,
			String descripcionCategoria) {
		super(titulo, descripcion, fuente, enlace, descripcionCategoria);

	}

	public MaterialPorPropuesta(String titulo, int id) {
		super(titulo, id);
	}

	private ArrayList<Propuesta> propuestas = new ArrayList<>();

	public void agregarPropuesta(Propuesta x) {

		propuestas.add(x);
	}

	public int cuantasPropuestas() {
		return propuestas.size();
	}

	public boolean esPrioritario() {
		return cuantasPropuestas() > 4;
	}
	public String getTipo() {
		return TIPO;
	}
	@Override
	public String getProcedencia() {
		// TODO Auto-generated method stub
		return null;
	}

	

}
