package Clases;

public class Panel {
	private int tamañoDeCelda;
	private int cantidadDeenergia;
	
	public Panel (int tamañoDeCelda, int cantidadDeenergia) {
		this.cantidadDeenergia= cantidadDeenergia;
		this.tamañoDeCelda=tamañoDeCelda;
	}
	
	public int getCantidadDeenergia() {
		return cantidadDeenergia;
	}

	public void setCantidadDeenergia(int cantidadDeenergia) {
		this.cantidadDeenergia = cantidadDeenergia;
	}

	public int getTamañoDeCelda() {
		return tamañoDeCelda;
	}

	public void setTamañoDeCelda(int tamañoDeCelda) {
		this.tamañoDeCelda = tamañoDeCelda;
	}
}
