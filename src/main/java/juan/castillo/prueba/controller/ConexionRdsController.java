package juan.castillo.prueba.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import juan.castillo.prueba.model.SesionConexion;
import juan.castillo.prueba.view.VistaHelper;

import java.sql.SQLException;

public class ConexionRdsController {

    @FXML private TextField txtHost;
    @FXML private TextField txtPort;
    @FXML private TextField txtDatabase;
    @FXML private TextField txtUser;
    @FXML private PasswordField txtPassword;

    @FXML
    public void initialize() {
        txtPort.setText("3306");
    }

    @FXML
    private void probarConexion() {
        if (!validarEntradas()) return;
        cargarDatos();
        try {
            if (SesionConexion.probarConexion()) {
                VistaHelper.mostrarAlerta(Alert.AlertType.INFORMATION, "Conexión exitosa",
                        "Conexión correcta con MySQL en AWS RDS.");
            }
        } catch (SQLException e) {
            VistaHelper.mostrarAlerta(Alert.AlertType.ERROR, "Error de conexión", e.getMessage());
        }
    }

    @FXML
    private void conectarYEntrar() {
        if (!validarEntradas()) return;
        cargarDatos();

        try {
            if (SesionConexion.probarConexion()) {
                VistaHelper.abrirVentana(
                        "/juan/castillo/prueba/menu_view.fxml",
                        "Hackathon 261-S2 - Menú Principal",
                        960,
                        600
                );
                Stage stageActual = (Stage) txtHost.getScene().getWindow();
                stageActual.close();
            }
        } catch (SQLException e) {
            VistaHelper.mostrarAlerta(Alert.AlertType.ERROR, "Conexión RDS fallida", e.getMessage());
        } catch (Exception e) {
            VistaHelper.mostrarAlerta(Alert.AlertType.ERROR, "Error al abrir menú", e.getMessage());
        }
    }

    private void cargarDatos() {
        SesionConexion.configurar(
                txtHost.getText(),
                txtPort.getText(),
                txtDatabase.getText(),
                txtUser.getText(),
                txtPassword.getText()
        );
    }

    private boolean validarEntradas() {
        if (txtHost.getText() == null || txtHost.getText().trim().isEmpty()
                || txtDatabase.getText() == null || txtDatabase.getText().trim().isEmpty()
                || txtUser.getText() == null || txtUser.getText().trim().isEmpty()) {
            VistaHelper.mostrarAlerta(Alert.AlertType.WARNING, "Campos obligatorios",
                    "Completa Host/Endpoint RDS, Base de Datos y Usuario.");
            return false;
        }
        return true;
    }
}

