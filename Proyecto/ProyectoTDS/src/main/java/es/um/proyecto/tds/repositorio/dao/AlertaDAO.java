package es.um.proyecto.tds.repositorio.dao;

import java.util.List;
import java.util.Optional;

import es.um.proyecto.tds.modelo.Alerta;

public interface AlertaDAO {

	
	public List<Alerta> getAll() throws Exception;
	
	public void crear(Alerta alerta) throws Exception;
	
	public Optional<Alerta> getById(int id) throws Exception;
	
	public void actualizar(Alerta alerta) throws Exception;
	
	public void borrar(int id) throws Exception;
}
