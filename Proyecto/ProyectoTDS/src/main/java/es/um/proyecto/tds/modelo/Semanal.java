package es.um.proyecto.tds.modelo;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;

public enum Semanal implements Periodicidad{
	INSTANCE;
	
	@Override
	public LocalDate getInicioPeriodo() {
	    LocalDate fechaActual = LocalDate.now();
	    return fechaActual.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));
	}

	@Override
	public LocalDate getFinPeriodo() {
		   LocalDate fechaActual = LocalDate.now();
		   return fechaActual.with(TemporalAdjusters.previousOrSame(DayOfWeek.SATURDAY));
	}

}
