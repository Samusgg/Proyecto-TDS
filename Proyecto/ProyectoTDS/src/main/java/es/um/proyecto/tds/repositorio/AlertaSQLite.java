package es.um.proyecto.tds.repositorio;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import es.um.proyecto.tds.modelo.Alerta;
import es.um.proyecto.tds.modelo.Categoria;
import es.um.proyecto.tds.modelo.Periodicidad;
import es.um.proyecto.tds.repositorio.dao.AlertaDAO;

enum AlertaSQLite implements AlertaDAO{
	INSTANCE;

	private static final String SQL_INSERT = "INSERT INTO Alerta (limite, periodicidad, categoria) VALUES (?,?,?)";
		
	private static final String SQL_CONSULTA_ALL = """
		    SELECT
		        a.id,
		        a.limite,
		        a.periodicidad,
		        c.nombre
		    FROM Alerta a
		    LEFT JOIN Categoria c ON a.categoria = c.nombre
		    """;

		private static final String SQL_CONSULTA = """
		    SELECT
		        a.id,
		        a.limite,
		        a.periodicidad,
		        c.nombre
		    FROM Alerta a
		    LEFT JOIN Categoria c ON a.categoria = c.nombre
		    WHERE a.id = ?
		    """;
	
	private static final String SQL_DELETE = "DELETE FROM Alerta WHERE id = ?";
	
	private static final String SQL_UPDATE = "UPDATE Alerta SET limite = ?, periodicidad = ?, categoria = ? WHERE id = ?";
	
	private Alerta reconstruir(ResultSet resultado) throws Exception {
	    Alerta alerta = new Alerta();

	    alerta.setId(resultado.getInt(1));
	    alerta.setLimite(resultado.getInt(2));
	    alerta.setPeriodicidad(Periodicidad.getPeriodicidad(resultado.getString(3)));

	    String nombreCategoria = resultado.getString(4);

	    if (nombreCategoria != null) {
	        Categoria categoria = new Categoria();
	        categoria.setNombre(nombreCategoria);
	        alerta.setCategoria(categoria);
	    }

	    return alerta;
	}
	
	@Override
	public List<Alerta> getAll() throws Exception  {
		try(SQLiteConection sqlCon = new SQLiteConection()){
			Connection c = sqlCon.getConexion();
			PreparedStatement stm = c.prepareStatement(SQL_CONSULTA_ALL);
			
			ResultSet resultado = stm.executeQuery();
		
			List<Alerta> listaAlertas = new ArrayList<>();
			
			while(resultado.next())
				listaAlertas.add(reconstruir(resultado));
			
			return listaAlertas;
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
			
			if(resultado.next()) 
				alertaOpt = Optional.of(reconstruir(resultado));
			
			return alertaOpt;
		}
	}
	
	@Override
	public void crear(Alerta alerta) throws Exception {
		try(SQLiteConection sqlCon = new SQLiteConection()){
			Connection c = sqlCon.getConexion();
			PreparedStatement stm = c.prepareStatement(SQL_INSERT, Statement.RETURN_GENERATED_KEYS);
			stm.setInt(1, alerta.getLimite());
			stm.setString(2, alerta.getPeriodicidad().getClass().getSimpleName().toUpperCase());
			
			String catName = alerta.getCategoria() != null ? alerta.getCategoria().getNombre() : null;
			stm.setString(3, catName);
			
			stm.execute();
			ResultSet resultado = stm.getGeneratedKeys();
			
			if(resultado.next())
				alerta.setId(resultado.getInt(1));
				
		}
	}
	
	@Override
	public void actualizar(Alerta alerta) throws Exception {
		try(SQLiteConection sqlCon = new SQLiteConection()){
			Connection c = sqlCon.getConexion();
			PreparedStatement stm = c.prepareStatement(SQL_UPDATE);
			stm.setInt(1, alerta.getLimite());
			stm.setString(2, alerta.getPeriodicidad().getClass().getSimpleName().toUpperCase());
			String catName = alerta.getCategoria() != null ? alerta.getCategoria().getNombre() : null;
			stm.setString(3, catName);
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
