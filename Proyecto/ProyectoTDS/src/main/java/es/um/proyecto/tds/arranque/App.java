package es.um.proyecto.tds.arranque;

import java.io.IOException;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader loader = new FXMLLoader(
                App.class.getResource("/es/um/proyecto/tds/view/main-view.fxml"));
        Scene scene = new Scene(loader.load(), 950, 640);
        stage.setTitle("Gestor de noticias");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
        
        /*
        try {
			SQLiteConection.crearBaseDatos();
			
			FactoryDAO factoryDAO = FactoryDAO.getFactoryDAO();
			RegistroDAO registroDAO = factoryDAO.getRegistroDAO();
			CategoriaDAO categoriaDAO = factoryDAO.getCategoriaDAO();
			
			Categoria categoria = new Categoria();
			categoria.setNombre("Alimentación");
			categoriaDAO.crear(categoria);
			
			Registro registro = new Registro();
			registro.setCantidad(100);
			registro.setCategoria(categoria.getNombre());
			registro.setCantidad(5);
			registro.setDivisa(Divisa.EUR);
			registro.setFecha(LocalDate.now());
			registro.setConcepto("Esto es una prueba.");
			registro.setMetodoPago("Bizum");
			registroDAO.crear(registro);
			
			System.out.printf("Id: %d\n", registro.getId());
			
			List<Registro> listaR = registroDAO.getAll();
			
			for(Registro r : listaR) {
			    System.out.printf("Id: %d | Cantidad: %d | Categoría: %s | Fecha: %s | Concepto: %s | Método de pago: %s%n",
			            r.getId(),
			            r.getCantidad(),
			            r.getCategoria(),
			            r.getFecha(),
			            r.getConcepto(),
			            r.getMetodoPago()
			    );
			}
			
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        */ 
       
    }
}
