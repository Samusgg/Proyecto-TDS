package es.um.proyecto.tds.repositorio;

import es.um.proyecto.tds.repositorio.dao.AlertaDAO;
import es.um.proyecto.tds.repositorio.dao.CategoriaDAO;
import es.um.proyecto.tds.repositorio.dao.CuentaCompartidaDAO;
import es.um.proyecto.tds.repositorio.dao.FactoryDAO;
import es.um.proyecto.tds.repositorio.dao.NotificacionDAO;
import es.um.proyecto.tds.repositorio.dao.ParticipanteDAO;
import es.um.proyecto.tds.repositorio.dao.RegistroDAO;

public class FactorySQLite extends FactoryDAO{

	@Override
	public RegistroDAO getRegistroDAO() {
		return RegistroSQLite.INSTANCE;
	}

	@Override
	public CategoriaDAO getCategoriaDAO() {
		return CategoriaSQLite.INSTANCE;
	}

	@Override
	public CuentaCompartidaDAO getCuentasCompartidasDAO() {
		return CuentaCompartidaSQLite.INSTANCE;
	}

	@Override
	public ParticipanteDAO getParticipanteDAO() {
		return ParticipanteSQLite.INSTANCE;
	}

	@Override
	public AlertaDAO getAlertaDAO() {
		return AlertaSQLite.INSTANCE;
	}
	
	
	@Override
	public NotificacionDAO getNotificacionDAO() {
		return NotificacionSQLite.INSTANCE;
	}


}
