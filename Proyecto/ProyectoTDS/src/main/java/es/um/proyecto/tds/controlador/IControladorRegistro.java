package es.um.proyecto.tds.controlador;

import java.util.List;

import es.um.proyecto.tds.modelo.Categoria;
import es.um.proyecto.tds.modelo.Registro;

//Controlador de registros Y CATEGORÍAS

public interface IControladorRegistro {

	// métodos para controlar las categorías
	List<Categoria> listarCategorias() throws Exception;

	void inicializarCategorias() throws Exception;

	void crearCategoria(Categoria categoria) throws Exception;

	void modificarCategoria(Categoria categoria, String nuevoNombre) throws Exception;

	void borrarCategoria(String nombre) throws Exception;

	// métodos para controlar los registros de gastos
	List<Registro> listarRegistros() throws Exception;

	Registro obtenerRegistro(int id) throws Exception;

	void crearRegistro(Registro registro) throws Exception;

	void modificarRegistro(Registro registro) throws Exception;

	void borrarRegistro(int id) throws Exception;
}
