package es.um.proyecto.tds.repositorio.dao;

import java.util.List;
import java.util.Optional;

import es.um.proyecto.tds.modelo.Notificacion;

public interface NotificacionDAO {
	public List<Notificacion> getAll() throws Exception;
	
	public void crear(Notificacion notificacion) throws Exception;
	
	public Optional<Notificacion> getById(int alerta, String fecha) throws Exception;
	
	public void actualizar(Notificacion notificacion) throws Exception;
	
	public void borrar(int alerta, String fecha) throws Exception;
}
