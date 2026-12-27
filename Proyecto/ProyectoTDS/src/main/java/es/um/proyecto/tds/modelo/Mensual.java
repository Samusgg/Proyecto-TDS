package es.um.proyecto.tds.modelo;

import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;

public enum Mensual implements Periodicidad{
	INSTANCE;
	
	@Override
	public LocalDate getInicioPeriodo() {
		   LocalDate fechaActual = LocalDate.now();
		   return fechaActual.with(TemporalAdjusters.firstDayOfMonth());
	}

	@Override
	public LocalDate getFinPeriodo() {
		   LocalDate fechaActual = LocalDate.now();
		   return fechaActual.with(TemporalAdjusters.lastDayOfMonth());
	}

}
