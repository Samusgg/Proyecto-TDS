package es.um.proyecto.tds.modelo;

public class Alerta {
	
	private int id;
	private double limite;
	private Categoria categoria;
	private Periodicidad periodicidad;
	
	public Alerta(double limite, Categoria categoria, Periodicidad periodicidad) {
		this.limite = limite;
		this.categoria = categoria;
		this.periodicidad = periodicidad;
	}
	
	public int getId() {
		return id;
	}
	
	public void setId(int id) {
		this.id = id;
	}
	
	public double getLimite() {
		return limite;
	}
	public void setLimite(double limite) {
		this.limite = limite;
	}
	
	public Categoria getCategoria() {
		return categoria;
	}
	
	public void setCategoria(Categoria categoria) {
		this.categoria = categoria;
	}
	public Periodicidad getPeriodicidad() {
		return periodicidad;
	}
	public void setPeriodicidad(Periodicidad periodicidad) {
		this.periodicidad = periodicidad;
	}

	@Override
	public String toString() {
		return "Alerta [id=" + id + ", limite=" + limite + ", categoria=" + categoria + ", Fecha de inicio=" + periodicidad.getInicioPeriodo().toString()+", Fecha de fin="+periodicidad.getFinPeriodo().toString()
				+ "]";
	}
	
	
}
