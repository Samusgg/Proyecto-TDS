package es.um.proyecto.tds.modelo;

public class Participante {
	
	private String cuentaCompartida;
	private String nombre;
	private int porcentaje;
	
	public String getCuentaCompartida() {
		return cuentaCompartida;
	}
	public void setCuentaCompartida(String cuentaCompartida) {
		this.cuentaCompartida = cuentaCompartida;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public int getPorcentaje() {
		return porcentaje;
	}
	public void setPorcentaje(int porcentaje) {
		this.porcentaje = porcentaje;
	}
}
