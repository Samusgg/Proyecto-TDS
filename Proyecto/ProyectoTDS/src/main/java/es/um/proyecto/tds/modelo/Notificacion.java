package es.um.proyecto.tds.modelo;

import java.time.LocalDate;

public class Notificacion {
	
	private int alerta;
	private LocalDate fecha;
	private boolean leida;
	
	public Notificacion(int alerta, LocalDate fecha, boolean leida) {
		this.alerta = alerta;
		this.fecha = fecha;
		this.leida = leida;
	}
	
	public int getAlerta() {
		return alerta;
	}
	public void setAlerta(int alerta) {
		this.alerta = alerta;
	}
	public LocalDate getFecha() {
		return fecha;
	}
	public void setFecha(LocalDate fecha) {
		this.fecha = fecha;
	}
	public boolean isLeida() {
		return leida;
	}
	public void setLeida(boolean leida) {
		this.leida = leida;
	}
}
