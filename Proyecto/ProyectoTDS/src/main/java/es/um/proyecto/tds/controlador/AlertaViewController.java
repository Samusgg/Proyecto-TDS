package es.um.proyecto.tds.controlador;

import es.um.proyecto.tds.modelo.Categoria;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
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
	@FXML private ListView<Categoria> lsCategoria;
    
    @FXML private Button btnCrearAlerta;
    
    
    // ---- Modelo ----
    private final ControladorRegistro controlador = ControladorRegistro.INSTANCE;
    
    @FXML
    private void initialize() {
    	txtLimiteGasto.setTextFormatter(
    			new TextFormatter<String>(change -> {
    				
    				String texto = change.getControlNewText();
    				if (texto.isEmpty() || texto.matches("\\d+(\\.\\d{0,2})?"))
    	                return change;
    	            

    	            return null;
    			})
    	);
    }

    //Acción asociado al botón para crear la alerta
    @FXML
    private void onCrearAlerta() {
    	
    	if(txtLimiteGasto.getText().isBlank() 
    			|| (!rbSemanal.isSelected() && !rbMensual.isSelected()) 
    			|| lsCategoria.getSelectionModel().getSelectedItem() == null) {
    		lblErrorLimiteGasto.setText("Se debe introducir un límite de gasto");
    	}
    }
    
}
