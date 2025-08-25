package Clases;

public class Electrodomestico {
	private String cantidaddeConsumo;
	private int energia;
	private Panel panel;
	public Electrodomestico (String cantidaddeConsumo, int energia, Panel panel) {
		this.cantidaddeConsumo = cantidaddeConsumo;
		this.energia= energia;
		this.panel=panel;
	}
	
	public Panel getPanel() {
		return panel;
	}
	public void setPanel(Panel panel) {
		this.panel = panel;
	}
	public int ConsumeEnergiaporHora() {
		return energia - 1;
	}
	public String getCantidaddeConsumo() {
		return cantidaddeConsumo;
	}

	public void setCantidaddeConsumo(String cantidaddeConsumo) {
		this.cantidaddeConsumo = cantidaddeConsumo;
	}

	public int getEnergia() {
		return energia;
	}

	public void setEnergia(int energia) {
		this.energia = energia;
	}

	
}
