package es.um.proyecto.tds.repositorio;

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
