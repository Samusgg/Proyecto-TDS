package es.um.proyecto.tds.arranque;

import java.io.IOException;
import es.um.proyecto.tds.controlador.ControladorRegistro;
import es.um.proyecto.tds.repositorio.SQLiteConection;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {

	// metodo que llama inicialmente JavaFX
    @Override
    public void start(Stage stage) throws IOException {
    	// se carga el fxml, se crea la escena y se carga en el stage la escena inicial
        FXMLLoader loader = new FXMLLoader(
                App.class.getResource("/es/um/proyecto/tds/view/main-view.fxml"));
        Scene scene = new Scene(loader.load(), 950, 640);
        stage.setTitle("Gestión de gastos");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
    	// se crea la base de datos inicial (las tablas) y las 4 categorías por defecto 
        try {
            SQLiteConection.crearBaseDatos();
            ControladorRegistro.INSTANCE.inicializarCategorias();
        } catch (Exception e) {
            e.printStackTrace();
        }
        // esto llama a JavaFX QUE LLAMA al metodo start
        launch(args);
       
    }
}
