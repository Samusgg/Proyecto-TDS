package es.um.proyecto.tds.repositorio;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import es.um.proyecto.tds.modelo.CuentaCompartida;
import es.um.proyecto.tds.repositorio.dao.CuentaCompartidaDAO;

enum CuentaCompartidaSQLite implements CuentaCompartidaDAO{
	INSTANCE;

	private static final String SQL_INSERT = "INSERT INTO CuentaCompartida (nombre) VALUES (?)";
	
	private static final String SQL_CONSULTA_ALL = "SELECT nombre FROM CuentaCompartida";

	private static final String SQL_DELETE = "DELETE FROM CuentaCompartida WHERE nombre = ?";
	
	private static final String SQL_UPDATE = "UPDATE CuentaCompartida SET nombre = ? WHERE nombre = ?";
			
	@Override
	public List<CuentaCompartida> getAll() throws Exception  {
		try(SQLiteConection sqlCon = new SQLiteConection()){
			Connection c = sqlCon.getConexion();
			PreparedStatement stm = c.prepareStatement(SQL_CONSULTA_ALL);
			
			ResultSet resultado = stm.executeQuery();
		
			List<CuentaCompartida> listaCuentaCompartida = new ArrayList<>();
			while(resultado.next()) {
				CuentaCompartida cuentaCompartida = new CuentaCompartida();
				cuentaCompartida.setNombre(resultado.getString(1));
				listaCuentaCompartida.add(cuentaCompartida);
			}
			return listaCuentaCompartida;
		}
	}
	
	@Override
	public void crear(CuentaCompartida cuentaCompartida) throws Exception {
		try(SQLiteConection sqlCon = new SQLiteConection()){
			Connection c = sqlCon.getConexion();
			PreparedStatement stm = c.prepareStatement(SQL_INSERT);
			stm.setString(1, cuentaCompartida.getNombre());
			stm.execute();
		}
	}
	
	@Override
	public void actualizar(CuentaCompartida cuentaCompartida, String nuevoNombre) throws Exception {
		try(SQLiteConection sqlCon = new SQLiteConection()){
			Connection c = sqlCon.getConexion();
			PreparedStatement stm = c.prepareStatement(SQL_UPDATE);
			stm.setString(1, nuevoNombre);
			stm.setString(2, cuentaCompartida.getNombre());
			
			stm.executeUpdate();
		}
	}
	
	@Override
	public void borrar(String cuentaCompartida) throws Exception {
		try(SQLiteConection sqlCon = new SQLiteConection()){
			Connection c = sqlCon.getConexion();
			PreparedStatement stm = c.prepareStatement(SQL_DELETE);
			stm.setString(1, cuentaCompartida);
			stm.executeUpdate();
		}
	}
}
