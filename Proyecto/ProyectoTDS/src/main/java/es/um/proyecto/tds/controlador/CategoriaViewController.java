package es.um.proyecto.tds.controlador;

import java.util.Optional;

import es.um.proyecto.tds.modelo.Categoria;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;

/**
 * Controlador JavaFX de la ventana de gestión de categorías
 */
public class CategoriaViewController {

    @FXML private ListView<Categoria> listaCategorias;
    @FXML private TextField txtNombreCategoria;
    @FXML private Label lblMensaje;

    private final ControladorRegistro controlador = ControladorRegistro.INSTANCE;
    private final ObservableList<Categoria> categorias = FXCollections.observableArrayList();

    @FXML
    private void initialize() {
        listaCategorias.setItems(categorias);
        listaCategorias.setPlaceholder(new Label("No hay categorías."));
        listaCategorias.getSelectionModel().selectedItemProperty().addListener((obs, anterior, actual) -> {
            if (actual != null) {
                txtNombreCategoria.setText(actual.getNombre());
                lblMensaje.setText("");
            }
        });
        recargar();
    }

    @FXML
    private void onCrearCategoria() {
        try {
            controlador.crearCategoria(txtNombreCategoria.getText());
            recargar();
            txtNombreCategoria.clear();
            mostrarMensaje("Categoría creada correctamente.", false);
        } catch (Exception e) {
            mostrarError(e.getMessage());
        }
    }

    @FXML
    private void onModificarCategoria() {
        Categoria seleccionada = listaCategorias.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {
            mostrarMensaje("Selecciona una categoría para modificar.", true);
            return;
        }
        try {
            controlador.modificarCategoria(seleccionada, txtNombreCategoria.getText());
            recargar();
            txtNombreCategoria.clear();
            mostrarMensaje("Categoría modificada correctamente.", false);
        } catch (Exception e) {
            mostrarError(e.getMessage());
        }
    }

    @FXML
    private void onBorrarCategoria() {
        Categoria seleccionada = listaCategorias.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {
            mostrarMensaje("Selecciona una categoría para borrar.", true);
            return;
        }

        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.setTitle("Eliminar categoría");
        confirmacion.setHeaderText(null);
        confirmacion.setContentText("¿Seguro que quieres borrar la categoría '" + seleccionada.getNombre() + "'?");
        Optional<ButtonType> respuesta = confirmacion.showAndWait();
        if (respuesta.isEmpty() || respuesta.get() != ButtonType.OK) {
            return;
        }

        try {
            controlador.borrarCategoria(seleccionada.getNombre());
            recargar();
            txtNombreCategoria.clear();
            mostrarMensaje("Categoría eliminada correctamente.", false);
        } catch (Exception e) {
            mostrarError(e.getMessage());
        }
    }

    private void recargar() {
        try {
            categorias.setAll(controlador.listarCategorias());
        } catch (Exception e) {
            mostrarError(e.getMessage());
        }
    }

    private void mostrarMensaje(String texto, boolean esError) {
        lblMensaje.setText(texto);
        lblMensaje.setStyle(esError ? "-fx-text-fill: #c0392b;" : "-fx-text-fill: #27ae60;");
    }

    private void mostrarError(String mensaje) {
        String texto = (mensaje == null || mensaje.isBlank()) ? "Ha ocurrido un error." : mensaje;
        mostrarMensaje(texto, true);
        Alert alerta = new Alert(Alert.AlertType.ERROR);
        alerta.setTitle("Error");
        alerta.setHeaderText(null);
        alerta.setContentText(texto);
        alerta.showAndWait();
    }
}
