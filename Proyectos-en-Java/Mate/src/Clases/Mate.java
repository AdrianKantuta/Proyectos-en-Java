package Clases;

public class Mate {
	private String deQuien;
	private int agua;
	private int yerba;
	
	Mate(String deQuien, int agua, int yerba) {
		this.deQuien = deQuien;
		this.agua = agua;
		this.yerba = yerba;
	}

	void Cebar(int variable) {
		agua += variable;
	}
	
	void tomar() {
		agua = 0;
	}
	
	boolean Lavado() {
		if (agua <= 0.9 * 10) {
			return true;
		} else {
			return false;
		}

	}

	public int getAgua() {
		return agua;
	}

	public void setAgua(int agua) {
		this.agua = agua;
	}

	public int getYerba() {
		return yerba;
	}

	public void setYerba(int yerba) {
		this.yerba = yerba;
	}

	public String getDeQuien() {
		return deQuien;
	}

	public void setDeQuien(String deQuien) {
		this.deQuien = deQuien;
	}

}
