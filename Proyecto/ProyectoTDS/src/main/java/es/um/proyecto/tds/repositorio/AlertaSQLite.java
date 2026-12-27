package es.um.proyecto.tds.repositorio;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import es.um.proyecto.tds.modelo.Alerta;
import es.um.proyecto.tds.modelo.Periodicidad;

enum AlertaSQLite implements AlertaDAO{
	INSTANCE;

	private static final String SQL_INSERT = "IINSERT INTO Alerta (limite, periodicidad, categoria) VALUES (?,?,?)";
	
	private static final String SQL_CONSULTA_ALL = "SELECT id, limite, periodicidad, categoria FROM Alerta";

	private static final String SQL_CONSULTA = "SELECT id, limite, periodicidad, categoria FROM Alerta WHERE id = ?";
	
	private static final String SQL_DELETE = "DELETE FROM Alerta WHERE id = ?";
	
	private static final String SQL_UPDATE = "UPDATE Alerta SET limite = ?, periodicidad = ?, categoria = ? WHERE id = ?";
	
	@Override
	public List<Alerta> getAll() throws Exception  {
		try(SQLiteConection sqlCon = new SQLiteConection()){
			Connection c = sqlCon.getConexion();
			PreparedStatement stm = c.prepareStatement(SQL_CONSULTA_ALL);
			
			ResultSet resultado = stm.executeQuery();
		
			List<Alerta> listaAlertas = new ArrayList<>();
			while(resultado.next()) {
				Alerta alerta = new Alerta();
				alerta.setId(resultado.getInt(1));
				alerta.setLimite(resultado.getInt(2));
				alerta.setPeriodicidad(Periodicidad.getPeriodicidad(resultado.getString(3)));
				alerta.setCategoria(resultado.getString(4));;
				listaAlertas.add(alerta);
			}
			return listaAlertas;
		}
	}
	
	@Override
	public void crear(Alerta alerta) throws Exception {
		try(SQLiteConection sqlCon = new SQLiteConection()){
			Connection c = sqlCon.getConexion();
			PreparedStatement stm = c.prepareStatement(SQL_INSERT, Statement.RETURN_GENERATED_KEYS);
			stm.setInt(1, alerta.getLimite());
			stm.setString(2, alerta.getPeriodicidad().getClass().getSimpleName().toUpperCase());
			stm.setString(3, alerta.getCategoria());
			
			stm.execute();
			ResultSet resultado = stm.getGeneratedKeys();
			
			if(resultado.next()) {
				alerta.setId(resultado.getInt(1));
			}	
		}
	}
	
	@Override
	public Optional<Alerta> getById(int id) throws Exception  {
		try(SQLiteConection sqlCon = new SQLiteConection()){
			Connection c = sqlCon.getConexion();
			PreparedStatement stm = c.prepareStatement(SQL_CONSULTA);
			stm.setInt(1, id);
			
			ResultSet resultado = stm.executeQuery();
		
			Optional<Alerta> alertaOpt = Optional.empty();
			if(resultado.next()) {
				Alerta alerta = new Alerta();
				alerta.setId(resultado.getInt(1));
				alerta.setLimite(resultado.getInt(2));
				alerta.setPeriodicidad(Periodicidad.getPeriodicidad(resultado.getString(3)));
				alerta.setCategoria(resultado.getString(4));;
				alertaOpt = Optional.of(alerta);
			}
			return alertaOpt;
		}
	}
	
	@Override
	public void actualizar(Alerta alerta) throws Exception {
		try(SQLiteConection sqlCon = new SQLiteConection()){
			Connection c = sqlCon.getConexion();
			PreparedStatement stm = c.prepareStatement(SQL_UPDATE);
			stm.setInt(1, alerta.getLimite());
			stm.setString(2, alerta.getPeriodicidad().getClass().getSimpleName().toUpperCase());
			stm.setString(3, alerta.getCategoria());
			stm.setInt(4, alerta.getId());
			
			stm.executeUpdate();
		}
	}
	
	@Override
	public void borrar(int id) throws Exception {
		try(SQLiteConection sqlCon = new SQLiteConection()){
			Connection c = sqlCon.getConexion();
			PreparedStatement stm = c.prepareStatement(SQL_DELETE);
			stm.setInt(1, id);
			stm.executeUpdate();
		}
	}
	
}
