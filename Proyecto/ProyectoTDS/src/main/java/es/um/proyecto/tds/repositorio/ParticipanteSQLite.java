package es.um.proyecto.tds.repositorio;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import es.um.proyecto.tds.modelo.Participante;
import es.um.proyecto.tds.repositorio.dao.ParticipanteDAO;

enum ParticipanteSQLite implements ParticipanteDAO{
	INSTANCE;
	
	private static final String SQL_INSERT = "INSERT INTO Participante (cuentaCompartida, nombre, porcentaje) VALUES (?,?,?)";
	
	private static final String SQL_CONSULTA_ALL = "SELECT cuentaCompartida, nombre, porcentaje FROM Participante";

	private static final String SQL_CONSULTA = "SELECT cuentaCompartida, nombre, porcentaje FROM Participante WHERE cuentaCompartida = ? AND nombre = ?";
	
	private static final String SQL_DELETE = "DELETE FROM Participante WHERE cuentaCompartida = ? AND nombre = ?";
	
	private static final String SQL_UPDATE = "UPDATE Participante SET porcentaje = ? WHERE cuentaCompartida = ? AND nombre = ?";
			
	@Override
	public List<Participante> getAll() throws Exception  {
		try(SQLiteConection sqlCon = new SQLiteConection()){
			Connection c = sqlCon.getConexion();
			PreparedStatement stm = c.prepareStatement(SQL_CONSULTA_ALL);
			
			ResultSet resultado = stm.executeQuery();
		
			List<Participante> listaParticipantes = new ArrayList<>();
			while(resultado.next()) {
				Participante participante = new Participante();
				participante.setCuentaCompartida(resultado.getString(1));
				participante.setNombre(resultado.getString(2));
				participante.setPorcentaje(resultado.getInt(3));
				
				listaParticipantes.add(participante);
			}
			return listaParticipantes;
		}
	}
	
	@Override
	public void crear(Participante cat) throws Exception {
		try(SQLiteConection sqlCon = new SQLiteConection()){
			Connection c = sqlCon.getConexion();
			PreparedStatement stm = c.prepareStatement(SQL_INSERT);
			stm.setString(1, cat.getCuentaCompartida());
			stm.setString(2, cat.getNombre());
			stm.setInt(3, cat.getPorcentaje());
			stm.execute();
		}
	}
	
	@Override
	public Optional<Participante> getById(String cuentaCompartida, String nombre) throws Exception  {
		try(SQLiteConection sqlCon = new SQLiteConection()){
			Connection c = sqlCon.getConexion();
			PreparedStatement stm = c.prepareStatement(SQL_CONSULTA);
			stm.setString(1, cuentaCompartida);
			stm.setString(2, nombre);
			ResultSet resultado = stm.executeQuery();
		
			Optional<Participante> participanteOpt = Optional.empty();
			if(resultado.next()) {
				Participante participante = new Participante();
				participante.setCuentaCompartida(resultado.getString(1));
				participante.setNombre(resultado.getString(2));
				participante.setPorcentaje(resultado.getInt(3));
				
				participanteOpt = Optional.of(participante);
			}
			return participanteOpt;
		}
	}
	
	@Override
	public void actualizar(Participante participante) throws Exception {
		try(SQLiteConection sqlCon = new SQLiteConection()){
			Connection c = sqlCon.getConexion();
			PreparedStatement stm = c.prepareStatement(SQL_UPDATE);
			stm.setInt(1, participante.getPorcentaje());
			stm.setString(2, participante.getCuentaCompartida());
			stm.setString(3, participante.getNombre());
			
			stm.executeUpdate();
		}
	}
	
	@Override
	public void borrar(String cuentaCompartida, String nombre) throws Exception {
		try(SQLiteConection sqlCon = new SQLiteConection()){
			Connection c = sqlCon.getConexion();
			PreparedStatement stm = c.prepareStatement(SQL_DELETE);
			stm.setString(1, cuentaCompartida);
			stm.setString(2, nombre);
			stm.executeUpdate();
		}
	}
}
