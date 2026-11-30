package juan.castillo.prueba;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class ProjectApplication extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/juan/castillo/prueba/conexion_rds_view.fxml")
        );
        Scene scene = new Scene(loader.load(), 540, 400);
        stage.setTitle("Hackathon 261-S2 - Conexión AWS RDS");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

