package es.um.proyecto.tds.repositorio;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import es.um.proyecto.tds.modelo.Notificacion;
import es.um.proyecto.tds.repositorio.dao.NotificacionDAO;
 
enum NotificacionSQLite implements NotificacionDAO{
	INSTANCE;
	
	private static final String SQL_INSERT = "INSERT INTO Notificacion (alerta, fecha, leida) VALUES (?,?,?)";
	
	private static final String SQL_SELECT_ALL = "SELECT alerta, fecha, leida FROM Notificacion";

	private static final String SQL_SELECT_BY = "SELECT alerta, fecha, leida FROM Notificacion WHERE alerta = ? AND fecha = ?";
	
	private static final String SQL_DELETE = "DELETE FROM Notificacion WHERE alerta = ? AND fecha = ?";
	
	private static final String SQL_UPDATE = "UPDATE Notificacion SET leida = ? WHERE alerta = ? AND fecha = ?";
			
	@Override
	public List<Notificacion> getAll() throws Exception  {
		try(SQLiteConection sqlCon = new SQLiteConection()){
			Connection c = sqlCon.getConexion();
			PreparedStatement stm = c.prepareStatement(SQL_SELECT_ALL);
			
			ResultSet resultado = stm.executeQuery();
		
			List<Notificacion> listaNotificacion = new ArrayList<>();
			while(resultado.next()) {
				int alerta = resultado.getInt(1);
				LocalDate fecha = LocalDate.parse(resultado.getString(2));
				boolean leida = resultado.getInt(1) == 1 ? true : false;
				Notificacion notificacion = new Notificacion(alerta, fecha, leida);
				
				listaNotificacion.add(notificacion);
			}
			return listaNotificacion;
		}
	}
	
	@Override
	public void crear(Notificacion notificacion) throws Exception {
		try(SQLiteConection sqlCon = new SQLiteConection()){
			Connection c = sqlCon.getConexion();
			PreparedStatement stm = c.prepareStatement(SQL_INSERT);
			
			stm.setInt(1, notificacion.getAlerta());
			stm.setString(2, notificacion.getFecha().toString());
			stm.setInt(3, notificacion.isLeida() ? 1 : 0);
			stm.execute();
		}
	}
	
	@Override
	public Optional<Notificacion> getById(int alerta, String fecha) throws Exception  {
		try(SQLiteConection sqlCon = new SQLiteConection()){
			Connection c = sqlCon.getConexion();
			PreparedStatement stm = c.prepareStatement(SQL_SELECT_BY);
			stm.setInt(1, alerta);
			stm.setString(2, fecha);
			
			ResultSet resultado = stm.executeQuery();
		
			Optional<Notificacion> notiOpt = Optional.empty();
			if(resultado.next()) {
				LocalDate fechaNotificacion = LocalDate.parse(resultado.getString(2));
				boolean leida = resultado.getInt(1) == 1 ? true : false;
				Notificacion notificacion = new Notificacion(alerta, fechaNotificacion, leida);
				
				notiOpt = Optional.of(notificacion);
			}
			return notiOpt;
		}
		
	}
	
	@Override
	public void actualizar(Notificacion notificacion) throws Exception {
		try(SQLiteConection sqlCon = new SQLiteConection()){
			Connection c = sqlCon.getConexion();
			PreparedStatement stm = c.prepareStatement(SQL_UPDATE);
			stm.setString(1, notificacion.getFecha().toString());
			stm.setInt(2, notificacion.getAlerta());
			stm.setInt(3, notificacion.isLeida() ? 1 : 0);
			
			stm.executeUpdate();
		}
	}
	
	@Override
	public void borrar(int alerta, String fecha) throws Exception {
		try(SQLiteConection sqlCon = new SQLiteConection()){
			Connection c = sqlCon.getConexion();
			PreparedStatement stm = c.prepareStatement(SQL_DELETE);
			stm.setInt(1, alerta);
			stm.setString(2, fecha);
			stm.executeUpdate();
		}
	}
}
