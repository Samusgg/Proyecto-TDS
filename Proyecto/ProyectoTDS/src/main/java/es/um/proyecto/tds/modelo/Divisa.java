package es.um.proyecto.tds.modelo;

public enum Divisa {
	
	EUR("€");
	
	private String simbolo;
	
	private Divisa(String simbolo) {
		this.simbolo = simbolo;
	}

	public String getSimbolo() {
		return simbolo;
	}
}
