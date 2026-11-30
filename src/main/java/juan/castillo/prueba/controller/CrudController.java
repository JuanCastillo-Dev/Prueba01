package juan.castillo.prueba.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import juan.castillo.prueba.model.Registro;
import juan.castillo.prueba.model.RegistroDAO;
import juan.castillo.prueba.model.ReporteService;
import juan.castillo.prueba.view.VistaHelper;

import java.sql.SQLException;
import java.util.LinkedHashMap;
import java.util.Map;

public class CrudController {

    @FXML private TextField txtDocumento;
    @FXML private TextField txtNombre;
    @FXML private TextField txtCorreo;
    @FXML private ComboBox<String> cmbCategoria;
    @FXML private RadioButton rbOpcionA;
    @FXML private RadioButton rbOpcionB;
    @FXML private RadioButton rbOtro;
    @FXML private CheckBox chkDestacado;

    @FXML private TableView<Registro> tblRegistros;
    @FXML private TableColumn<Registro, Integer> colId;
    @FXML private TableColumn<Registro, String> colDocumento;
    @FXML private TableColumn<Registro, String> colNombre;
    @FXML private TableColumn<Registro, String> colCategoria;
    @FXML private TableColumn<Registro, String> colTipo;
    @FXML private TableColumn<Registro, Boolean> colDestacado;

    private final RegistroDAO dao = new RegistroDAO();
    private final ObservableList<Registro> datosTabla = FXCollections.observableArrayList();
    private Map<String, Integer> mapaCategorias = new LinkedHashMap<>();
    private Integer idSeleccionado = null;

    @FXML
    public void initialize() {
        ToggleGroup grupoTipo = new ToggleGroup();
        rbOpcionA.setToggleGroup(grupoTipo);
        rbOpcionB.setToggleGroup(grupoTipo);
        rbOtro.setToggleGroup(grupoTipo);
        rbOpcionA.setSelected(true);

        colId.setCellValueFactory(new PropertyValueFactory<>("idRegistro"));
        colDocumento.setCellValueFactory(new PropertyValueFactory<>("documentoCodigo"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombreCompleto"));
        colCategoria.setCellValueFactory(new PropertyValueFactory<>("nombreCategoria"));
        colTipo.setCellValueFactory(new PropertyValueFactory<>("tipoSeleccion"));
        colDestacado.setCellValueFactory(new PropertyValueFactory<>("destacado"));

        tblRegistros.setItems(datosTabla);

        tblRegistros.getSelectionModel().selectedItemProperty().addListener((obs, oldSel, newSel) -> {
            if (newSel != null) {
                cargarEnFormulario(newSel);
            }
        });

        cargarCategorias();
        listarRegistros();
    }

    private void cargarCategorias() {
        try {
            mapaCategorias = dao.obtenerCategoriasActivas();
            cmbCategoria.setItems(FXCollections.observableArrayList(mapaCategorias.keySet()));
            if (!cmbCategoria.getItems().isEmpty()) {
                cmbCategoria.getSelectionModel().selectFirst();
            }
        } catch (SQLException e) {
            VistaHelper.mostrarAlerta(Alert.AlertType.ERROR, "Error al cargar categorías", e.getMessage());
        }
    }

    @FXML
    public void listarRegistros() {
        try {
            datosTabla.setAll(dao.listarActivos());
        } catch (SQLException e) {
            VistaHelper.mostrarAlerta(Alert.AlertType.ERROR, "Error al listar registros", e.getMessage());
        }
    }

    @FXML
    public void guardarRegistro() {
        if (!validarCampos()) return;
        try {
            if (dao.insertar(construirRegistro(0))) {
                VistaHelper.mostrarAlerta(Alert.AlertType.INFORMATION, "Guardado", "Registro creado correctamente.");
                limpiarFormulario();
                listarRegistros();
            }
        } catch (SQLException e) {
            VistaHelper.mostrarAlerta(Alert.AlertType.WARNING, "Restricción / Error SQL", e.getMessage());
        }
    }

    @FXML
    public void actualizarRegistro() {
        if (idSeleccionado == null) {
            VistaHelper.mostrarAlerta(Alert.AlertType.WARNING, "Selección requerida", "Selecciona un registro para modificar.");
            return;
        }
        if (!validarCampos()) return;

        try {
            if (dao.actualizar(construirRegistro(idSeleccionado))) {
                VistaHelper.mostrarAlerta(Alert.AlertType.INFORMATION, "Actualizado", "Registro modificado correctamente.");
                limpiarFormulario();
                listarRegistros();
            }
        } catch (SQLException e) {
            VistaHelper.mostrarAlerta(Alert.AlertType.WARNING, "Restricción / Error SQL", e.getMessage());
        }
    }

    @FXML
    public void eliminarRegistroLogico() {
        if (idSeleccionado == null) {
            VistaHelper.mostrarAlerta(Alert.AlertType.WARNING, "Selección requerida", "Selecciona un registro para eliminar.");
            return;
        }
        try {
            if (dao.eliminarLogico(idSeleccionado)) {
                VistaHelper.mostrarAlerta(Alert.AlertType.INFORMATION, "Eliminado lógicamente", "Registro desactivado correctamente.");
                limpiarFormulario();
                listarRegistros();
            }
        } catch (SQLException e) {
            VistaHelper.mostrarAlerta(Alert.AlertType.ERROR, "Error al eliminar lógicamente", e.getMessage());
        }
    }

    @FXML
    public void generarReporteJasper() {
        try {
            ReporteService.mostrarReporteRegistros();
        } catch (Exception e) {
            VistaHelper.mostrarAlerta(Alert.AlertType.ERROR, "Error de JasperReport", e.getMessage());
        }
    }

    @FXML
    public void limpiarFormulario() {
        idSeleccionado = null;
        txtDocumento.clear();
        txtNombre.clear();
        txtCorreo.clear();
        if (!cmbCategoria.getItems().isEmpty()) {
            cmbCategoria.getSelectionModel().selectFirst();
        }
        rbOpcionA.setSelected(true);
        chkDestacado.setSelected(false);
        tblRegistros.getSelectionModel().clearSelection();
    }

    private void cargarEnFormulario(Registro reg) {
        idSeleccionado = reg.getIdRegistro();
        txtDocumento.setText(reg.getDocumentoCodigo());
        txtNombre.setText(reg.getNombreCompleto());
        txtCorreo.setText(reg.getCorreoContacto() == null ? "" : reg.getCorreoContacto());
        cmbCategoria.setValue(reg.getNombreCategoria());
        chkDestacado.setSelected(reg.isDestacado());

        if ("OpcionB".equalsIgnoreCase(reg.getTipoSeleccion())) {
            rbOpcionB.setSelected(true);
        } else if ("Otro".equalsIgnoreCase(reg.getTipoSeleccion())) {
            rbOtro.setSelected(true);
        } else {
            rbOpcionA.setSelected(true);
        }
    }

    private Registro construirRegistro(int id) {
        String cat = cmbCategoria.getValue();
        int idCat = mapaCategorias.getOrDefault(cat, 1);
        String tipo = rbOpcionB.isSelected() ? "OpcionB" : (rbOtro.isSelected() ? "Otro" : "OpcionA");

        Registro r = new Registro();
        r.setIdRegistro(id);
        r.setIdCategoria(idCat);
        r.setNombreCategoria(cat);
        r.setDocumentoCodigo(txtDocumento.getText());
        r.setNombreCompleto(txtNombre.getText());
        r.setCorreoContacto(txtCorreo.getText());
        r.setTipoSeleccion(tipo);
        r.setDestacado(chkDestacado.isSelected());
        r.setActivo(true);
        return r;
    }

    private boolean validarCampos() {
        if (txtDocumento.getText() == null || txtDocumento.getText().trim().isEmpty()) {
            VistaHelper.mostrarAlerta(Alert.AlertType.WARNING, "Validación", "Ingresa el documento o código.");
            return false;
        }
        if (txtNombre.getText() == null || txtNombre.getText().trim().isEmpty()) {
            VistaHelper.mostrarAlerta(Alert.AlertType.WARNING, "Validación", "Ingresa el nombre completo.");
            return false;
        }
        if (cmbCategoria.getValue() == null) {
            VistaHelper.mostrarAlerta(Alert.AlertType.WARNING, "Validación", "Selecciona una categoría.");
            return false;
        }
        return true;
    }
}

