package es.um.proyecto.tds.controlador;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import es.um.proyecto.tds.modelo.*;
import es.um.proyecto.tds.repositorio.*;
import es.um.proyecto.tds.repositorio.dao.AlertaDAO;
import es.um.proyecto.tds.repositorio.dao.CategoriaDAO;
import es.um.proyecto.tds.repositorio.dao.FactoryDAO;
import es.um.proyecto.tds.repositorio.dao.NotificacionDAO;
import es.um.proyecto.tds.repositorio.dao.RegistroDAO;
import javafx.scene.control.Alert;

// Controlador de registros Y CATEGORÍAS concreto. (Singleton)

public enum ControladorRegistro implements IControladorRegistro {

	INSTANCE;

	// Los DAO acceden al respositorio de categorias y de registros
	private final CategoriaDAO categoriaDAO;
	private final RegistroDAO registroDAO;
	private final AlertaDAO alertaDAO;
	private final NotificacionDAO notificacionDAO;
	private Map<Categoria, BigDecimal> sumasPorCategoria;
	private BigDecimal sumaGlobal = BigDecimal.ZERO;
	
	ControladorRegistro() {
		FactoryDAO factory = FactoryDAO.getFactoryDAO();
		this.categoriaDAO = factory.getCategoriaDAO();
		this.registroDAO = factory.getRegistroDAO();
		this.alertaDAO = factory.getAlertaDAO();
		this.notificacionDAO = factory.getNotificacionDAO();
		actualizarGastos();
	}
	
	private void actualizarGastos() {
		try {
			this.sumasPorCategoria = registroDAO.getAll().stream().collect(Collectors.groupingBy(
			Registro::getCategoria, 
			Collectors.reducing(
				BigDecimal.ZERO, 
				Registro::getCantidad, 
				BigDecimal::add))
			);
			
			this.sumaGlobal = categoriaDAO.getAll().stream()
				    .map(cat -> sumasPorCategoria.getOrDefault(cat, BigDecimal.ZERO))
				    .reduce(BigDecimal.ZERO, BigDecimal::add);
		
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	// CATEGORÍAS -----------------------------------------------------------

	@Override
	public List<Categoria> listarCategorias() throws Exception {
		try {
			return categoriaDAO.getAll();
		} catch (Exception e) {
			System.err
					.println("[ControladorRegistro] No se pudieron cargar las categorías de la base de datos. Detalle: "
							+ e.getMessage());
			e.printStackTrace();
			throw new Exception("No se pudieron cargar las categorías de la base de datos.", e);
		}
	}

	@Override
	public void inicializarCategorias() throws Exception {
		List<String> nombres = List.of("Alimentación", "Transporte", "Entretenimiento",
				Categoria.CATEGORIA_POR_DEFECTO);
		for (String nombre : nombres) {
			if (!existeCategoria(nombre)) {
				Categoria categoria = new Categoria(nombre);
				try {
					categoriaDAO.crear(categoria);
				} catch (Exception e) {
					System.err.println(
							"[ControladorRegistro] No se pudo guardar la categoría en la base de datos. Detalle: "
									+ e.getMessage());
					e.printStackTrace();
					throw new Exception("No se pudo guardar la categoría en la base de datos.", e);
				}
			}
		}
	}

	@Override
	// la categoria se crea normalizada
	public void crearCategoria(Categoria categoria) throws Exception {
		if (categoria == null) {
			throw new IllegalArgumentException("La categoría no puede ser nula.");
		}

		// quitamos los espacios iniciales y finales y lo pasa todo a minusculas
		String nombreNormalizado = normalizarNombre(categoria.getNombre());

		if (nombreNormalizado.isEmpty()) {
			throw new IllegalArgumentException("El nombre de la categoría no puede estar vacío.");
		}
		if (existeCategoria(nombreNormalizado)) {
			throw new IllegalArgumentException("Ya existe una categoría con el nombre '" + nombreNormalizado + "'.");
		}
		categoria.setNombre(nombreNormalizado);
		try {
			categoriaDAO.crear(categoria);
		} catch (Exception e) {
			System.err.println("[ControladorRegistro] No se pudo guardar la categoría en la base de datos. Detalle: "
					+ e.getMessage());
			e.printStackTrace();
			throw new Exception("No se pudo guardar la categoría en la base de datos.", e);
		}
	}

	@Override
	public void crearCategoria(String nombre) throws Exception {
		Categoria categoria = new Categoria(nombre);
		crearCategoria(categoria);
	}

	@Override
	public void modificarCategoria(Categoria categoria, String nuevoNombre) throws Exception {
		if (categoria == null) {
			throw new IllegalArgumentException("La categoría no puede ser nula.");
		}

		// ver si está en la BD
		Categoria existente = buscarCategoria(categoria.getNombre());
		if (existente == null) {
			throw new IllegalArgumentException("La categoría '" + categoria.getNombre() + "' no existe en la BD.");
		}

		// comprobar que el nuevo nombre es válido y se normaliza
		String nombreNuevo = normalizarNombre(nuevoNombre);
		if (nombreNuevo.isEmpty()) {
			throw new IllegalArgumentException("El nuevo nombre de la categoría no puede estar vacío ni ser nulo.");
		}

		// sacamos del stream la que ya existe
		// luego comprobamos si el nuevo nombre ya existe ya en alguna categoria
		boolean duplicado = listarCategorias().stream().filter(c -> !c.getNombre().equals(existente.getNombre()))
				.anyMatch(c -> c.getNombre().equals(nombreNuevo));
		if (duplicado) {
			throw new IllegalArgumentException("Ya existe una categoría con el nombre '" + nombreNuevo + "'.");
		}
		// para que con ON UPDATE CASCADE se actualicen también los Registros
		try {
			categoriaDAO.actualizar(existente, nombreNuevo);
		} catch (Exception e) {
			System.err.println("[ControladorRegistro] No se pudo modificar la categoría en la base de datos. Detalle: "
					+ e.getMessage());
			e.printStackTrace();
			throw new Exception("No se pudo modificar la categoría en la base de datos.", e);
		}
	}

	@Override
	public void borrarCategoria(String nombre) throws Exception {
		// nombre valido?
		String nombreBuscado = normalizarNombre(nombre);
		if (nombreBuscado.isEmpty())
			throw new IllegalArgumentException("Debe indicar el nombre de la categoría a borrar e indicar un nombre válido.");
		
		// existe la categoria con ese nombre en la BD?
		Categoria existente = buscarCategoria(nombreBuscado);
		if (existente == null)
			throw new IllegalArgumentException("La categoría '" + nombreBuscado + "' no existe en la BD.");
		

		// SOLO se borra si no hay ningún gasto con esa categoria
		String nombreReal = existente.getNombre();
		boolean tieneGastos = listarRegistros().stream().anyMatch(r -> r.getCategoria() != null
				&& r.getCategoria().getNombre() != null && r.getCategoria().getNombre().equalsIgnoreCase(nombreReal));
		if (tieneGastos) {
			throw new IllegalArgumentException(
					"No se puede borrar la categoría '" + nombreReal + "' porque tiene gastos asociados.");
		}
		try {
			categoriaDAO.borrar(nombreReal);
		} catch (Exception e) {
			System.err.println("[ControladorRegistro] No se pudo borrar la categoría de la base de datos. Detalle: "
					+ e.getMessage());
			e.printStackTrace();
			throw new Exception("No se pudo borrar la categoría de la base de datos.", e);
		}
	}

	// REGISTROS -----------------------------------------------------------

	@Override
	public List<Registro> listarRegistros() throws Exception {
		try {
			return registroDAO.getAll();
		} catch (Exception e) {
			System.err.println("[ControladorRegistro] No se pudieron cargar los gastos de la base de datos. Detalle: "
					+ e.getMessage());
			e.printStackTrace();
			throw new Exception("No se pudieron cargar los gastos de la base de datos.", e);
		}
	}

	@Override
	public Registro obtenerRegistro(int id) throws Exception {
		// geyById devuelve un optional, con ElseThrow devolvemos un registro
		// Optional.get() o lanzamos excepcion
		Optional<Registro> registro;
		try {
			registro = registroDAO.getById(id);
		} catch (Exception e) {
			System.err.println("[ControladorRegistro] No se pudo consultar el gasto en la base de datos. Detalle: "
					+ e.getMessage());
			e.printStackTrace();
			throw new Exception("No se pudo consultar el gasto en la base de datos.", e);
		}
		return registro.orElseThrow(() -> new IllegalArgumentException("No existe el registro con id " + id + "."));
	}

	@Override
	public void crearRegistro(Registro registro) throws Exception {
		if (registro == null)
			throw new IllegalArgumentException("El registro no puede ser nulo.");
		
		if (registro.getId() != 0)
			throw new IllegalArgumentException("Un registro nuevo no puede tener id asignado.");
		
		validarRegistro(registro);
		
		try {
			registroDAO.crear(registro);
			actualizarGastos();
			
			List<Alerta> alertas = alertaDAO.getAll();
			
			alertas.stream()
		    .filter(a -> a.getCategoria() == null ||
		                 a.getCategoria().equals(registro.getCategoria()))
		    .filter(a -> {
		        BigDecimal suma = a.getCategoria() == null
		                ? sumaGlobal
		                : sumasPorCategoria.getOrDefault(
		                        a.getCategoria(), BigDecimal.ZERO);

		        return suma.compareTo(
		                BigDecimal.valueOf(a.getLimite())) > 0;
		    })
		    .forEach(a -> {
		        // Generar notificación
				try {
					Notificacion notificacion = new Notificacion(a.getId(), LocalDate.now(), false);
					notificacionDAO.crear(notificacion);
					double limite = a.getLimite();
					
					Alert warning = new Alert(Alert.AlertType.WARNING);
					warning.setTitle("Notificación");
					warning.setHeaderText(null);
					String suma = a.getCategoria() == null ? 
							sumaGlobal.toString() : 
							sumasPorCategoria.getOrDefault(a.getCategoria(), BigDecimal.ZERO).toString();
					warning.setContentText("Se ha excedido el límite de gasto "+limite+" con una cantidad de "+suma);
					warning.showAndWait();
				} catch (Exception e) {
					e.printStackTrace();
				}
		    });
			
		} catch (Exception e) {
			System.err.println("[ControladorRegistro] No se pudo guardar el gasto en la base de datos. Detalle: "
					+ e.getMessage());
			e.printStackTrace();
			throw new Exception("No se pudo guardar el gasto en la base de datos.", e);
		}
	}

	@Override
	public void crearRegistro(LocalDate fecha, BigDecimal cantidad, Categoria categoria, String concepto, String metodoPago) throws Exception {
		Registro registro = new Registro(fecha, cantidad, categoria);
		registro.setConcepto(concepto != null ? concepto : "");
		registro.setMetodoPago(metodoPago != null ? metodoPago : "");
		crearRegistro(registro);
	}

	@Override
	public void modificarRegistro(Registro registro) throws Exception {
		if (registro == null)
			throw new IllegalArgumentException("El registro no puede ser nulo.");
		
		if (registro.getId() <= 0)
			throw new IllegalArgumentException("El registro debe tener un id válido para poder modificarse.");
		
		obtenerRegistro(registro.getId());
		validarRegistro(registro);

		try {
			registroDAO.actualizar(registro);
		} catch (Exception e) {
			System.err.println("[ControladorRegistro] No se pudo modificar el gasto en la base de datos. Detalle: "
					+ e.getMessage());
			e.printStackTrace();
			throw new Exception("No se pudo modificar el gasto en la base de datos.", e);
		}
	}

	@Override
	public void modificarRegistro(int id, LocalDate fecha, BigDecimal cantidad, Categoria categoria, String concepto, String metodoPago) throws Exception {
		Registro registro = obtenerRegistro(id);
		registro.setFecha(fecha);
		registro.setCantidad(cantidad);
		registro.setCategoria(categoria);
		registro.setConcepto(concepto != null ? concepto : "");
		registro.setMetodoPago(metodoPago != null ? metodoPago : "");
		modificarRegistro(registro);
	}

	@Override
	public void borrarRegistro(int id) throws Exception {
		// lanza excepcion si el registro buscado no existe
		obtenerRegistro(id);
		// lanza exception si no se puede borrar el registro en la base de datos
		try {
			registroDAO.borrar(id);
		} catch (Exception e) {
			System.err.println(
					"[ControladorRegistro] No se pudo borrar el gasto de la base de datos. Detalle: " + e.getMessage());
			e.printStackTrace();
			throw new Exception("No se pudo borrar el gasto de la base de datos.", e);
		}
	}

	// Validaciones y utilidades para el controlador
	// -----------------------------------------------

	// Quitamos espacios al principio y al final y todo a minusculas
	private String normalizarNombre(String nombre) {
		if (nombre == null)
			return "";
		
		return nombre.trim().toLowerCase();
	}

	private Categoria buscarCategoria(String nombre) throws Exception {
		String nombreBuscado = normalizarNombre(nombre);
		if (nombreBuscado.isEmpty())
			return null;
		
		return listarCategorias().stream()
				.filter(c -> c.getNombre() != null && normalizarNombre(c.getNombre()).equals(nombreBuscado)).findFirst()
				.orElse(null);
	}

	private boolean existeCategoria(String nombre) throws Exception {
		return buscarCategoria(nombre) != null;
	}

	// Antes de llamar al dao se comprueba si se cumple con los valores logicos del
	// modelo
	private void validarRegistro(Registro registro) throws Exception {
		List<String> errores = new ArrayList<>();

		// fecha valida
		if (registro.getFecha() == null)
			errores.add("Falta la fecha.");
		

		// cantidad positiva
		if (registro.getCantidad() == null || registro.getCantidad().compareTo(BigDecimal.ZERO) <= 0)
			errores.add("El importe debe ser un mayor que 0.");
		

		// categoria valida y existente
		String nombreCategoria = registro.getCategoria() != null ? registro.getCategoria().getNombre() : null;
		if (nombreCategoria == null || nombreCategoria.isBlank()) {
			errores.add("La categoría es obligatoria.");
		} else {
			Categoria existente = buscarCategoria(nombreCategoria);
			if (existente == null) {
				errores.add("La categoría '" + nombreCategoria + "' no existe en la BD.");
			} else {
				registro.setCategoria(existente);
			}
		}

		// si hay algun error, debemos lanzar la expcepcion
		if (!errores.isEmpty())
			throw new IllegalArgumentException("No se puede guardar el registro:\n - " + String.join("\n - ", errores));
		
	}

	@Override
	public List<Alerta> getAlertasAll() throws Exception {
		try {
			return alertaDAO.getAll();
		} catch (Exception e) {
			System.err
					.println("[ControladorRegistro] No se pudieron cargar las alertas de la base de datos. Detalle: "
							+ e.getMessage());
			e.printStackTrace();
			throw new Exception("No se pudieron cargar las alertas de la base de datos.", e);
		}
	}
	
	@Override
	public List<Alerta> getAlertasBy(Categoria categoria) throws Exception {
		try {
			return alertaDAO.getAll();
		} catch (Exception e) {
			System.err
					.println("[ControladorRegistro] No se pudieron cargar las alertas de la base de datos. Detalle: "
							+ e.getMessage());
			e.printStackTrace();
			throw new Exception("No se pudieron cargar las alertas de la base de datos.", e);
		}
	}

	@Override
	public void crearAlertas(double limite, Categoria categoria, Periodicidad periodicidad) throws Exception {
		Alerta alerta = new Alerta(limite, categoria, periodicidad);
		
		try {
			alertaDAO.crear(alerta);
		} catch (Exception e) {
			System.err.println("[ControladorRegistro] No se pudo guardar la alerta en la base de datos. Detalle: "
					+ e.getMessage());
			e.printStackTrace();
			throw new Exception("No se pudo guardar la alerta en la base de datos.", e);
		}
	}

	@Override
	public void modificarAlertas(int id, double limite, Categoria categoria, Periodicidad periodicidad)
			throws Exception {
		Alerta alerta = new Alerta(limite, categoria, periodicidad);
		alerta.setId(id);
		alertaDAO.actualizar(alerta);
		
	}

	@Override
	public void borrarAlertas(int id) throws Exception {
		alertaDAO.borrar(id);
	}
}
