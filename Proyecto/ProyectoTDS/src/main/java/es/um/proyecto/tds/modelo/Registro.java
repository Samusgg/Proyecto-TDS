package es.um.proyecto.tds.modelo;

import java.time.LocalDate;

public class Registro {
	
	private int id;
	private String concepto;
	private int cantidad;
	private LocalDate fecha;
	private String metodoPago;
	private Divisa divisa;
	private String categoria;
	private String cuentaCompartida;
	private String participante;
	
	public int getId() {
		return id;
	}
	
	public void setId(int id) {
		this.id = id;
	}
	
	public String getConcepto() {
		return concepto;
	}
	public void setConcepto(String concepto) {
		this.concepto = concepto;
	}
	public int getCantidad() {
		return cantidad;
	}
	public void setCantidad(int cantidad) {
		this.cantidad = cantidad;
	}
	public LocalDate getFecha() {
		return fecha;
	}
	public void setFecha(LocalDate fecha) {
		this.fecha = fecha;
	}
	public String getMetodoPago() {
		return metodoPago;
	}
	public void setMetodoPago(String metodoPago) {
		this.metodoPago = metodoPago;
	}
	public Divisa getDivisa() {
		return divisa;
	}
	public void setDivisa(Divisa divisa) {
		this.divisa = divisa;
	}
	public String getCategoria() {
		return categoria;
	}
	public void setCategoria(String categoria) {
		this.categoria = categoria;
	}
	
	public String getCuentaCompartida() {
		return cuentaCompartida;
	}

	public void setCuentaCompartida(String cuentaCompartida) {
		this.cuentaCompartida = cuentaCompartida;
	}
	
	public String getParticipante() {
		return participante;
	}
	public void setParticipante(String participante) {
		this.participante = participante;
	}	
}
