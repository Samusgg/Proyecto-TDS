package es.um.proyecto.tds.controlador;

import es.um.proyecto.tds.arranque.App;
import es.um.proyecto.tds.modelo.*;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Rectangle2D;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Screen;
import javafx.stage.Stage;

/**
 * Controlador JavaFX de la ventana principal
 */
public class MainViewController {
    // ---- Vista (inyectada desde main-view.fxml) ----
    @FXML private ComboBox<Categoria> cmbFiltroCategoria;
    @FXML private ComboBox<String> cmbOrden;
    @FXML private TextField txtBusqueda;
    @FXML private Label lblTitulo;
    @FXML private TextArea txtDetalle;
    @FXML private Button btnMarcarLeida;
    @FXML private TextField txtNewTitle;
    @FXML private TextArea txtNewText;
    @FXML private ComboBox<Categoria> cmbNuevaCategoria;
    @FXML private ComboBox<String> cmbFormato;
    @FXML private Label lblEstadisticas;
    @FXML private Label lblMensaje;
    @FXML private Button btnNoLeidas;
    @FXML private Button btnAbrirVentana;
    @FXML private Button btnAddAlerta;

    // ---- Modelo ----
    private final ControladorRegistro controlador = ControladorRegistro.INSTANCE;
    private boolean filtroNoLeidasActivo = false;
    private final String PATH_VIEW_ALERTA = "/es/um/proyecto/tds/view/alerta-view.fxml";
    private final String PATH_VIEW_LECTURA = "/es/um/proyecto/tds/view/lectura-view.fxml";
    private final double WIDTH = 0.33;
    private final double HEIGHT = 0.2;
    private final int MIN_WIDTH_WINDOW = 500;
    private final int MIN_HEIGHT_WINDOW = 320;
    private final int MAX_WIDTH_WINDOW = 980;
    private final int MAX_HEIGHT_WINDOW = 400;
    
    @FXML
    private void initialize() {
        try {
			cmbFiltroCategoria.getItems().setAll(controlador.listarCategorias());
			cmbNuevaCategoria.getItems().setAll(controlador.listarCategorias());
	        cmbOrden.getItems().setAll("Sin ordenar", "Título (A-Z)", "Sección", "No leídas primero");
	        cmbOrden.setValue("Sin ordenar");
	        cmbFormato.getItems().setAll("TXT", "CSV");
	        cmbFormato.setValue("TXT");
	        refrescarLista();
		} catch (Exception e) {
			e.printStackTrace();
		}
    }

    // ------------------------------------------------------------------
    // Manejadores de eventos
    // ------------------------------------------------------------------

    @FXML
    private void onFiltrar() {
        refrescarLista();
    }

    @FXML
    private void onAddAlerta() {
    	FXMLLoader loader = new FXMLLoader(
                App.class.getResource(PATH_VIEW_ALERTA));
    	
    	Scene scene;
		try {
			
			//La ventana se creará respecto a un 33% de la resolución de la pantalla para el ancho
			//y un 20% de la resolución de la pantalla para el alto
			Screen screen = Screen.getPrimary();
			Rectangle2D bounds = screen.getVisualBounds();

			double width = bounds.getWidth() * WIDTH;
			double height = bounds.getHeight() * HEIGHT;
			
			scene = new Scene(loader.load(), width, height);
			Stage stage = new Stage();
	        stage.setTitle("Creación de una nueva alerta");
	        stage.setScene(scene);
	        stage.setMinWidth(MIN_WIDTH_WINDOW);
	        stage.setMaxWidth(MAX_WIDTH_WINDOW);
	        stage.setMinHeight(MIN_HEIGHT_WINDOW);
	        stage.setMaxHeight(MAX_HEIGHT_WINDOW);
	        stage.show();
		} catch (IOException e) {
			e.printStackTrace();
		}
    }

    @FXML
    private void onMarcarLeida() {
    	
    }

    @FXML
    private void onAgregarNoticia() {
        String titulo = txtNewTitle.getText();
        String texto = txtNewText.getText();
        Categoria seccion = cmbNuevaCategoria.getValue();

        // Reglas de validación
        if (titulo == null || titulo.isBlank()) {
            mensaje("El título es obligatorio.");
            return;
        }
        if (texto == null || texto.trim().length() < 20) {
            mensaje("El texto debe tener al menos 20 caracteres.");
            return;
        }
        if (seccion == null) {
            mensaje("Debe elegir una sección.");
            return;
        }

        txtNewTitle.clear();
        txtNewText.clear();
        cmbNuevaCategoria.setValue(null);
        refrescarLista();
        mensaje("Noticia añadida correctamente.");
    }

    @FXML
    private void onImportarAgencia() {
        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setHeaderText("Importar desde agencia");
        alerta.setContentText("Funcionalidad pendiente de implementar.");
        alerta.showAndWait();
    }
    
    @FXML
    private void onNoLeidas() {
    	filtroNoLeidasActivo = !filtroNoLeidasActivo;
    	refrescarLista();
    }

    @FXML
    private void onAbrirVentana(){
    	
    	FXMLLoader loader = new FXMLLoader(
                App.class.getResource(PATH_VIEW_LECTURA));
    	
    	Scene scene;
		try {
			scene = new Scene(loader.load(), 600, 600);
			Stage stage = new Stage();
	        stage.setTitle("Información de la noticia");
	        stage.setScene(scene);
	        stage.show();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    	
    }
    // ------------------------------------------------------------------
    // Lógica de la pantalla
    // ------------------------------------------------------------------

    private void refrescarLista() {
      
    }

    private void mostrarDetalle() {
       
    }

    private void actualizarEstadisticas() {
       
    }

    private void mensaje(String texto) {
        lblMensaje.setText(texto);
    }
}
