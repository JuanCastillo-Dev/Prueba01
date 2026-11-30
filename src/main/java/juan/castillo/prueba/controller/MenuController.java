package juan.castillo.prueba.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import juan.castillo.prueba.model.ReporteService;
import juan.castillo.prueba.view.VistaHelper;

public class MenuController {

    @FXML
    private void abrirModuloCrud() {
        try {
            VistaHelper.abrirVentana(
                    "/juan/castillo/prueba/crud_view.fxml",
                    "Hackathon 261-S2 - Gestión CRUD",
                    1120,
                    650
            );
        } catch (Exception e) {
            VistaHelper.mostrarAlerta(Alert.AlertType.ERROR, "Error al abrir CRUD", e.getMessage());
        }
    }

    @FXML
    private void generarReporteJasper() {
        try {
            ReporteService.mostrarReporteRegistros();
        } catch (Exception e) {
            VistaHelper.mostrarAlerta(Alert.AlertType.ERROR, "Error de JasperReport", e.getMessage());
        }
    }
}

