package es.um.proyecto.tds.repositorio.dao;

import java.util.List;
import java.util.Optional;

import es.um.proyecto.tds.modelo.Categoria;

public interface CategoriaDAO {

	public List<Categoria> getAll() throws Exception;
	
	public Optional<Categoria> getBy(String nombre) throws Exception;
	
	public void crear(Categoria cat) throws Exception;
	
	public void actualizar(Categoria cat, String nuevoNombre) throws Exception;
	
	public void borrar(String cat) throws Exception;
	
}
