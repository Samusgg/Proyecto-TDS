package es.um.proyecto.tds.repositorio;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import es.um.proyecto.tds.modelo.Categoria;

enum CategoriaSQLite implements CategoriaDAO{
	INSTANCE;

	private static final String SQL_INSERT = "INSERT INTO Categoria (nombre) VALUES (?)";
	
	private static final String SQL_CONSULTA_ALL = "SELECT nombre FROM Categoria";

	private static final String SQL_DELETE = "DELETE FROM Categoria WHERE nombre = ?";
	
	private static final String SQL_UPDATE = "UPDATE Categoria SET nombre = ? WHERE nombre = ?";
			
	@Override
	public List<Categoria> getAll() throws Exception  {
		try(SQLiteConection sqlCon = new SQLiteConection()){
			Connection c = sqlCon.getConexion();
			PreparedStatement stm = c.prepareStatement(SQL_CONSULTA_ALL);
			
			ResultSet resultado = stm.executeQuery();
		
			List<Categoria> listaCategorias = new ArrayList<>();
			while(resultado.next()) {
				Categoria cat = new Categoria();
				cat.setNombre(resultado.getString(1));
				listaCategorias.add(cat);
			}
			return listaCategorias;
		}
	}
	
	@Override
	public void crear(Categoria cat) throws Exception {
		try(SQLiteConection sqlCon = new SQLiteConection()){
			Connection c = sqlCon.getConexion();
			PreparedStatement stm = c.prepareStatement(SQL_INSERT);
			stm.setString(1, cat.getNombre());
			stm.execute();
		}
	}
	
	@Override
	public void actualizar(Categoria cat, String nuevoNombre) throws Exception {
		try(SQLiteConection sqlCon = new SQLiteConection()){
			Connection c = sqlCon.getConexion();
			PreparedStatement stm = c.prepareStatement(SQL_UPDATE);
			stm.setString(1, nuevoNombre);
			stm.setString(2, cat.getNombre());
			
			stm.executeUpdate();
		}
	}
	
	@Override
	public void borrar(String cat) throws Exception {
		try(SQLiteConection sqlCon = new SQLiteConection()){
			Connection c = sqlCon.getConexion();
			PreparedStatement stm = c.prepareStatement(SQL_DELETE);
			stm.setString(1, cat);
			stm.executeUpdate();
		}
	}
}
