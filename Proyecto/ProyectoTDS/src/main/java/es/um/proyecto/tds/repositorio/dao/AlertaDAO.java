package es.um.proyecto.tds.repositorio.dao;

import java.util.List;
import java.util.Optional;

import es.um.proyecto.tds.modelo.Alerta;
import es.um.proyecto.tds.modelo.Categoria;

public interface AlertaDAO {

	public Optional<Alerta> getById(int id) throws Exception;
	
	public List<Alerta> getAll() throws Exception;
	
	public List<Alerta> getByCategory(Categoria categoria) throws Exception;
	
	public void crear(Alerta alerta) throws Exception;
	
	public void actualizar(Alerta alerta) throws Exception;
	
	public void borrar(int id) throws Exception;
}
