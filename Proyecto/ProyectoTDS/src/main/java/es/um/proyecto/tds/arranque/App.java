package es.um.proyecto.tds.arranque;

import es.um.proyecto.tds.controlador.ControladorRegistro;
import es.um.proyecto.tds.repositorio.SQLiteConection;

public class App {
    public static void main(String[] args) {
    	try {
			SQLiteConection.crearBaseDatos();
			ControladorRegistro.INSTANCE.inicializarCategorias();
		} catch (Exception e) {
			e.printStackTrace();
		}
    }
}
