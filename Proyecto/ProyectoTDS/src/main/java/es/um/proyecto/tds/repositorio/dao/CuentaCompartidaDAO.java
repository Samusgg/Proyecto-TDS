package es.um.proyecto.tds.repositorio.dao;

import java.util.List;

import es.um.proyecto.tds.modelo.CuentaCompartida;

public interface CuentaCompartidaDAO {

	public List<CuentaCompartida> getAll() throws Exception;
	
	public void crear(CuentaCompartida cuentaCompartida) throws Exception;
	
	public void actualizar(CuentaCompartida cuentaCompartida, String nuevoNombre) throws Exception;
	
	public void borrar(String cuentaCompartida) throws Exception;
}
