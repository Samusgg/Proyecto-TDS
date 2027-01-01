package es.um.proyecto.tds.repositorio;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import es.um.proyecto.tds.modelo.Categoria;
import es.um.proyecto.tds.modelo.Divisa;
import es.um.proyecto.tds.modelo.Registro;
import es.um.proyecto.tds.repositorio.dao.RegistroDAO;

enum RegistroSQLite implements RegistroDAO {
	INSTANCE;
	
	private static final String SQL_CONSULTA_ALL = """
												SELECT id, concepto, cantidad, fecha, metodoPago, divisa, categoria, cuentaCompartida, participante FROM Registro
											   """;
	
	private static final String SQL_INSERT = """
												INSERT INTO Registro (concepto, cantidad, fecha, metodoPago, divisa, categoria, cuentaCompartida, participante) 
												VALUES (?,?,?,?,?,?,?,?)
											 """;
	
	private static final String SQL_CONSULTA = """
												SELECT id, concepto, cantidad, fecha, metodoPago, divisa, categoria, cuentaCompartida, participante FROM Registro WHERE id = ?
											   """;
	
	private static final String SQL_DELETE = "DELETE FROM Registro WHERE id = ?";
	
	private static final String SQL_UPDATE = """	
												UPDATE Registro
												SET concepto         = ?,
												    cantidad         = ?,
												    fecha            = ?,
												    metodoPago       = ?,
												    divisa           = ?,
												    categoria        = ?,
												    cuentaCompartida = ?,
												    participante     = ?
												WHERE id = ?
											  """;
	
	@Override
	public List<Registro> getAll() throws Exception  {
		try(SQLiteConection sqlCon = new SQLiteConection()){
			Connection c = sqlCon.getConexion();
			PreparedStatement stm = c.prepareStatement(SQL_CONSULTA_ALL);
			
			ResultSet resultado = stm.executeQuery();
		
			List<Registro> listaRegistros = new ArrayList<>();
			while(resultado.next()) {
				Registro registro = new Registro();
				registro.setId(resultado.getInt(1));
				registro.setConcepto(resultado.getString(2));
				registro.setCantidad(resultado.getBigDecimal(3));
				registro.setFecha(LocalDate.parse(resultado.getString(4)));
				registro.setMetodoPago(resultado.getString(5));
				registro.setDivisa(Divisa.valueOf(resultado.getString(6)));
				Categoria categoria = new Categoria();
				categoria.setNombre(resultado.getString(7));
				registro.setCategoria(categoria);
				registro.setCuentaCompartida(resultado.getString(8));
				registro.setParticipante(resultado.getString(9));
				
				listaRegistros.add(registro);
			}
			return listaRegistros;
		}
	}
	
	@Override
	public void crear(Registro r) throws Exception {
		try(SQLiteConection sqlCon = new SQLiteConection()){
			Connection c = sqlCon.getConexion();
			PreparedStatement stm = c.prepareStatement(SQL_INSERT, Statement.RETURN_GENERATED_KEYS);
			stm.setString(1, r.getConcepto());
			stm.setBigDecimal(2, r.getCantidad());
			stm.setString(3, r.getFecha().toString());
			stm.setString(4, r.getMetodoPago());
			stm.setString(5, r.getDivisa().name());
			stm.setString(6, r.getCategoria().getNombre());
			stm.setString(7, r.getCuentaCompartida());
			stm.setString(8, r.getParticipante());
			
			stm.execute();
			ResultSet resultado = stm.getGeneratedKeys();
			
			if(resultado.next()) {
				r.setId(resultado.getInt(1));
			}	
		}
	}
	
	@Override
	public Optional<Registro> getById(int id) throws Exception  {
		try(SQLiteConection sqlCon = new SQLiteConection()){
			Connection c = sqlCon.getConexion();
			PreparedStatement stm = c.prepareStatement(SQL_CONSULTA);
			stm.setInt(1, id);
			
			ResultSet resultado = stm.executeQuery();
		
			Optional<Registro> regOpt = Optional.empty();
			if(resultado.next()) {				
				Registro registro = new Registro();
				registro.setId(resultado.getInt(1));
				registro.setConcepto(resultado.getString(2));
				registro.setCantidad(resultado.getBigDecimal(3));
				registro.setFecha(LocalDate.parse(resultado.getString(4)));
				registro.setMetodoPago(resultado.getString(5));
				registro.setDivisa(Divisa.valueOf(resultado.getString(6)));
				Categoria categoria = new Categoria();
				categoria.setNombre(resultado.getString(7));
				registro.setCategoria(categoria);
				registro.setCuentaCompartida(resultado.getString(8));
				registro.setParticipante(resultado.getString(9));
				
				regOpt = Optional.of(registro);
			}	
			return regOpt;
		}
	}
	
	@Override
	public void actualizar(Registro r) throws Exception {
		try(SQLiteConection sqlCon = new SQLiteConection()){
			Connection c = sqlCon.getConexion();
			PreparedStatement stm = c.prepareStatement(SQL_UPDATE);
			stm.setString(1, r.getConcepto());
			stm.setBigDecimal(2, r.getCantidad());
			stm.setString(3, r.getFecha().toString());
			stm.setString(4, r.getMetodoPago());
			stm.setString(5, r.getDivisa().name());
			stm.setString(6, r.getCategoria().getNombre());
			stm.setString(7, r.getCuentaCompartida());
			stm.setString(8, r.getParticipante());
			stm.setInt(9, r.getId());
			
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
