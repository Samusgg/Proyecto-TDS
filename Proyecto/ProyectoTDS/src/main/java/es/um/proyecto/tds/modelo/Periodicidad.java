package es.um.proyecto.tds.modelo;

import java.time.LocalDate;
import java.util.Map;

public interface  Periodicidad {
	
	public static final Map<String,Periodicidad> MAPA_TIPOS = Map.of("SEMANAL", Semanal.INSTANCE , 
																      "MENSUAL", Mensual.INSTANCE);
	
	public LocalDate getInicioPeriodo();
	public LocalDate getFinPeriodo();
	
	public static Periodicidad getPeriodicidad(String tipo) {
		return MAPA_TIPOS.get(tipo.toUpperCase());
	}
}
