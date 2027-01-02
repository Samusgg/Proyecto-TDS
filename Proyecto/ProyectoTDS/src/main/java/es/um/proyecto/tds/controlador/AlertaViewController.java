package es.um.proyecto.tds.controlador;


import es.um.proyecto.tds.modelo.Categoria;
import es.um.proyecto.tds.modelo.Periodicidad;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.TextFormatter;


/**
 * Controlador JavaFX de la ventana principal
 */
public class AlertaViewController {
	
	@FXML private Label lblTituloAlerta;
	
	@FXML private Label lblLimiteGasto;
	@FXML private TextField txtLimiteGasto;
	@FXML private Label lblErrorLimiteGasto;
	
	@FXML private Label lblPeriodicidad;
	@FXML private RadioButton rbSemanal;
	@FXML private RadioButton rbMensual;
	
	@FXML private Label lblCategoria;
	@FXML private ComboBox<Categoria> cmbCategoria;
	
    @FXML private Button btnCrearAlerta;
    
    
    // ---- Modelo ----
    private final ControladorRegistro controlador = ControladorRegistro.INSTANCE;
    private final ObservableList<Categoria> categorias = FXCollections.observableArrayList();

    @FXML
    private void initialize() {
    	txtLimiteGasto.setTextFormatter(
    			new TextFormatter<String>(change -> {
    				
    				String texto = change.getControlNewText();
    				if (texto.isEmpty() || texto.matches("\\d{1,7}(\\.\\d{0,2})?"))
    	                return change;
    	            

    	            return null;
    			})
    	);
    	
    	rbSemanal.setSelected(true);
    	
    	cmbCategoria.setPromptText("No hay categorías.");
    	cmbCategoria.setItems(categorias);
    	recargar();
    	cmbCategoria.getSelectionModel().selectLast();
    }

    private void recargar() {
        try {
        	categorias.setAll(controlador.listarCategorias());
        	categorias.add(new Categoria("Ninguna"));
        } catch (Exception e) {
            mostrarError(e.getMessage());
        }
    }

    private void mostrarError(String mensaje) {
        String texto = (mensaje == null || mensaje.isBlank()) ? "Ha ocurrido un error." : mensaje;
        Alert alerta = new Alert(Alert.AlertType.ERROR);
        alerta.setTitle("Error");
        alerta.setHeaderText(null);
        alerta.setContentText(texto);
        alerta.showAndWait();
    }
    
    //Acción asociado al botón para crear la alerta
    @FXML
    private void onCrearAlerta() throws Exception {
    	
    	if(txtLimiteGasto.getText().isBlank()) mostrarError("Se debe introducir un límite de gasto");
    	else {
    		double limite = Double.valueOf(txtLimiteGasto.getText());
    		Categoria elegida = cmbCategoria.getSelectionModel().getSelectedItem();
    		Categoria categoria = elegida.getNombre().equals("Ninguna") ? null : elegida;
    		String strPeriodicidad = rbSemanal.isSelected() ? "SEMANAL" : "MENSUAL";
    		Periodicidad periodicidad = Periodicidad.MAPA_TIPOS.get(strPeriodicidad);
    		
    		controlador.crearAlertas(limite, categoria, periodicidad);
    		limpiarCasillas();
    	}
    }
    
    private void limpiarCasillas() {
    	txtLimiteGasto.clear();
    	rbSemanal.setSelected(true);
    	cmbCategoria.getSelectionModel().selectLast();
    }
}
