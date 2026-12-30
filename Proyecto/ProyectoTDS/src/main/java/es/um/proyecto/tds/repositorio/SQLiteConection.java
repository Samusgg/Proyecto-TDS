package es.um.proyecto.tds.repositorio;

import java.sql.*;

public class SQLiteConection implements AutoCloseable {

	private Connection conexion;

	SQLiteConection() throws SQLException {
		conexion = DriverManager.getConnection(BaseDatosUtils.URL);
		// Para que se cumplan las claves foráneas
		try (Statement st = conexion.createStatement()) {
			st.execute("PRAGMA foreign_keys = ON");
		}
	}
	
	Connection getConexion() {
		return conexion;
	}
	
	public static void crearBaseDatos() throws Exception {
		try(SQLiteConection sqlCon = new SQLiteConection()){
			Connection c = sqlCon.getConexion();
			Statement st = c.createStatement();
			st.execute(BaseDatosUtils.CREAR_CATEGORIA);
			st.execute(BaseDatosUtils.CREAR_CUENTA_COMPARTIDA);
			st.execute(BaseDatosUtils.CREAR_PARTICIPANTE);
			st.execute(BaseDatosUtils.CREAR_REGISTRO);
			st.execute(BaseDatosUtils.CREAR_ALERTA);
			st.execute(BaseDatosUtils.CREAR_NOTIFICACION);
		}
	}
	
	@Override
	public void close() throws Exception {
		try {
			if (conexion != null) {
				conexion.close();
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

}
