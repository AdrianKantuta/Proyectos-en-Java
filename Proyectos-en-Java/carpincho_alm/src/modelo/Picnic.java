package modelo;

import java.util.ArrayList;

public class Picnic {
	private ArrayList<Carpincho> carpinchos = new ArrayList<>();

	public void irAPasear(Carpincho c) {
		this.carpinchos.add(c);
	}

	public int totalDeCache() {
		int s = 0;
		for (Carpincho carpincho : carpinchos) {
			s += carpincho.cache();
		}
		return s;
	}

	public boolean enLaBristol() {
		return totalDeCache() > 80;
	}
}
