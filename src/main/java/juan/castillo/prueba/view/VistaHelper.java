package juan.castillo.prueba.view;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

public class VistaHelper {

    public static void abrirVentana(String rutaFxml, String titulo, int ancho, int alto) throws Exception {
        FXMLLoader loader = new FXMLLoader(VistaHelper.class.getResource(rutaFxml));
        Stage stage = new Stage();
        stage.setTitle(titulo);
        stage.setScene(new Scene(loader.load(), ancho, alto));
        stage.show();
    }

    public static void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}

