package es.um.proyecto.tds.repositorio;

class BaseDatosUtils {

	static final String URL = "jdbc:sqlite:basedatos.db";
	
	static final String CREAR_CATEGORIA =
	        """
	        CREATE TABLE IF NOT EXISTS Categoria (
	            nombre TEXT NOT NULL PRIMARY KEY
	        );
	        """;

	static final String CREAR_CUENTA_COMPARTIDA =
	        """
	        CREATE TABLE IF NOT EXISTS CuentaCompartida (
	            nombre TEXT NOT NULL PRIMARY KEY
	        );
	        """;

	// Entidad débil de CuentaCompartida
	static final String CREAR_PARTICIPANTE =
	        """
	        CREATE TABLE IF NOT EXISTS Participante (
	            cuentaCompartida TEXT    NOT NULL,
	            nombre           TEXT    NOT NULL,
	            porcentaje       NUMERIC NOT NULL CHECK (porcentaje BETWEEN 0 AND 100),
	            PRIMARY KEY (cuentaCompartida, nombre),
	            FOREIGN KEY (cuentaCompartida) REFERENCES CuentaCompartida (nombre)
	                ON UPDATE CASCADE ON DELETE CASCADE
	        );
	        """;

	static final String CREAR_REGISTRO =
	        """
	        CREATE TABLE IF NOT EXISTS Registro (
	            id               INTEGER PRIMARY KEY AUTOINCREMENT,
	            concepto         TEXT    NOT NULL,
	            cantidad         NUMERIC NOT NULL,
	            fecha            TEXT    NOT NULL CHECK (fecha IS date(fecha)),  -- AAAA-MM-DD
	            metodoPago       TEXT    NOT NULL,
	            divisa           TEXT    NOT NULL CHECK (divisa IN ('EUR')),
	            categoria        TEXT    NOT NULL,   -- (1,1)
	            cuentaCompartida TEXT,               -- (0,1) pagador
	            participante     TEXT,               -- (0,1) pagador
	            CHECK ((cuentaCompartida IS NULL) = (participante IS NULL)),
	            FOREIGN KEY (categoria) REFERENCES Categoria (nombre)
	                ON UPDATE CASCADE ON DELETE RESTRICT,
	            FOREIGN KEY (cuentaCompartida, participante) REFERENCES Participante (cuentaCompartida, nombre)
	                ON UPDATE CASCADE ON DELETE SET NULL
	        );
	        """;

	static final String CREAR_ALERTA =
	        """
	        CREATE TABLE IF NOT EXISTS Alerta (
	            id           INTEGER PRIMARY KEY AUTOINCREMENT,
	            limite       NUMERIC NOT NULL CHECK (limite > 0),
	            periodicidad TEXT    NOT NULL CHECK (periodicidad IN ('SEMANAL', 'MENSUAL')),  -- D1
	            categoria    TEXT,   -- (0,1)
	            FOREIGN KEY (categoria) REFERENCES Categoria (nombre)
	                ON UPDATE CASCADE ON DELETE CASCADE
	        );
	        """;

	// Entidad débil de Alerta
	static final String CREAR_NOTIFICACION =
	        """
	        CREATE TABLE IF NOT EXISTS Notificacion (
	            alerta INTEGER NOT NULL,
	            fecha  TEXT    NOT NULL CHECK (fecha IS date(fecha)),  -- AAAA-MM-DD
	            leida  INTEGER NOT NULL DEFAULT 0 CHECK (leida IN (0, 1)),
	            PRIMARY KEY (alerta, fecha),
	            FOREIGN KEY (alerta) REFERENCES Alerta (id)
	                ON UPDATE CASCADE ON DELETE CASCADE
	        );
	        """;
}
