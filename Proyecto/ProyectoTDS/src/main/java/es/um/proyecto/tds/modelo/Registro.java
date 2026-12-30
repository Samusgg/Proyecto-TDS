package es.um.proyecto.tds.modelo;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Registro {
	
	private static int ID_POR_DEFECTO = 0;
	
	private int id;
	private String concepto;
	private BigDecimal cantidad;
	private LocalDate fecha;
	private String metodoPago;
	private Divisa divisa;
	private Categoria categoria;
	private String cuentaCompartida;
	private String participante;
	
	
	// constructor vacío
	public Registro() {
		this(ID_POR_DEFECTO, "", BigDecimal.ZERO, null, "", Divisa.EUR, null, null, null);
	}
	
	// creación sin id inicial
	public Registro(String concepto, BigDecimal cantidad, LocalDate fecha, String metodoPago,
			Divisa divisa, Categoria categoria, String cuentaCompartida, String participante) {
		this(ID_POR_DEFECTO, concepto, cantidad, fecha, metodoPago, divisa, categoria, cuentaCompartida, participante);
	}
	
	// reconstrucción desde BD con id REAL asignado por SQLite
	public Registro(int id, String concepto, BigDecimal cantidad, LocalDate fecha, String metodoPago,
			Divisa divisa, Categoria categoria, String cuentaCompartida, String participante) {
		this.id = id;
		this.concepto = concepto;
		this.cantidad = cantidad;
		this.fecha = fecha;
		this.metodoPago = metodoPago;
		this.divisa = divisa;
		this.categoria = categoria;
		this.cuentaCompartida = cuentaCompartida;
		this.participante = participante;
	}
	
	// constructor con lo esencial
	public Registro(LocalDate fecha, BigDecimal cantidad, Categoria categoria) {
		this("", cantidad, fecha, "", Divisa.EUR, categoria, null, null);
	}
	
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
	public BigDecimal getCantidad() {
		return cantidad;
	}
	public void setCantidad(BigDecimal cantidad) {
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
	public Categoria getCategoria() {
		return categoria;
	}
	public void setCategoria(Categoria categoria) {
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
