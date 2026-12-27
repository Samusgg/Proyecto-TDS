package es.um.proyecto.tds.repositorio;

import java.util.List;

import es.um.proyecto.tds.modelo.Categoria;

public interface CategoriaDAO {

	public List<Categoria> getAll() throws Exception;
	
	public void crear(Categoria cat) throws Exception;
	
	public void actualizar(Categoria cat, String nuevoNombre) throws Exception;
	
	public void borrar(String cat) throws Exception;
	
}
