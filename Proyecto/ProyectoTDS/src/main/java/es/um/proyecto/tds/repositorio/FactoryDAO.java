package es.um.proyecto.tds.repositorio;

public abstract class FactoryDAO {
	
	public static FactoryDAO getFactoryDAO () {
		return new FactorySQLite();
	}
	
	
	public abstract RegistroDAO getRegistroDAO();
	public abstract CategoriaDAO getCategoriaDAO();
	public abstract CuentaCompartidaDAO getCuentasCompartidasDAO();
	public abstract ParticipanteDAO getParticipanteDAO();
	public abstract AlertaDAO getAlertaDAO();
	public abstract NotificacionDAO getNotificacionDAO();
}
