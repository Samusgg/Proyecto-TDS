package es.um.proyecto.tds.modelo;

public class Categoria {

	public static final String CATEGORIA_POR_DEFECTO = "otros";

	private String nombre;
	
	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	@Override
	public String toString() {
		return nombre;
	}
}