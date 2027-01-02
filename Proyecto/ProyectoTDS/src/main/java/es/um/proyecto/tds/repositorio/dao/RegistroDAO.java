package es.um.proyecto.tds.repositorio.dao;


import java.util.List;
import java.util.Optional;

import es.um.proyecto.tds.modelo.Categoria;
import es.um.proyecto.tds.modelo.Registro;

public interface RegistroDAO {
	public Optional<Registro> getById(int id) throws Exception;

	public List<Registro> getAll() throws Exception;
	
	public List<Registro> getByCategory(Categoria categoria) throws Exception;
	
	public void crear(Registro r) throws Exception;
	
	public void actualizar(Registro r) throws Exception;
	
	public void borrar(int id) throws Exception;

}
