package es.um.proyecto.tds.repositorio.dao;

import java.util.List;
import java.util.Optional;

import es.um.proyecto.tds.modelo.Participante;

public interface ParticipanteDAO {


	public List<Participante> getAll() throws Exception;
	
	public void crear(Participante cat) throws Exception;
	
	public Optional<Participante> getById(String cuentaCompartida, String nombre) throws Exception;
	
	public void actualizar(Participante participante) throws Exception;
	
	public void borrar(String cuentaCompartida, String nombre) throws Exception;
	
}
