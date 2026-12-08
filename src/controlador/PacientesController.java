package controlador;

import dao.PacienteDAO;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import modelo.Paciente;

import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.List;

public class PacientesController {

    @FXML private TextField txtBuscar;
    @FXML private TableView<Paciente> tablaPacientes;
    @FXML private TableColumn<Paciente, String> colDocumento;
    @FXML private TableColumn<Paciente, String> colNombre;
    @FXML private TableColumn<Paciente, String> colApellidos;
    @FXML private TableColumn<Paciente, String> colTelefono;
    @FXML private TableColumn<Paciente, String> colEmail;
    @FXML private TableColumn<Paciente, String> colSeguro;
    @FXML private TableColumn<Paciente, String> colObservaciones;

    @FXML private ComboBox<String> cmbTipoId;
    @FXML private TextField txtNumId;
    @FXML private TextField txtNombre;
    @FXML private TextField txtApellidos;
    @FXML private TextField txtTelefono;
    @FXML private TextField txtEmail;
    @FXML private DatePicker dpFechaNac;
    @FXML private TextField txtSeguro;
    @FXML private TextField txtObservaciones;
    @FXML private Label lblMensaje;

    private final PacienteDAO pacienteDAO = new PacienteDAO();

    @FXML
    public void initialize() {
        // Enlazar columnas de la tabla con los getters de Paciente
    	colDocumento.setCellValueFactory(new PropertyValueFactory<>("documentoFormateado"));
    	colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
    	colApellidos.setCellValueFactory(new PropertyValueFactory<>("apellidos"));
    	colTelefono.setCellValueFactory(new PropertyValueFactory<>("telefono"));
    	colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
    	colSeguro.setCellValueFactory(new PropertyValueFactory<>("seguro"));
    	colObservaciones.setCellValueFactory(new PropertyValueFactory<>("observaciones"));
        cmbTipoId.getItems().addAll("NIF", "NIE", "PASAPORTE", "OTROS");
        cmbTipoId.setValue("NIF");

        cargarTabla(pacienteDAO.listarActivos());
    }

    private void cargarTabla(List<Paciente> lista) {
        tablaPacientes.setItems(FXCollections.observableArrayList(lista));
    }

    @FXML
    private void onBuscar() {
        String filtro = txtBuscar.getText().trim();       
        cargarTabla(pacienteDAO.buscar(filtro));
    }

    @FXML
    private void onVerTodos() {
        txtBuscar.clear();
        cargarTabla(pacienteDAO.listarActivos());
    }
    
    @FXML
    private void onModificarPaciente() {
        mostrarMensaje("🔧 Modificar paciente: disponible próximamente...", false);
    }

    @FXML
    private void onGuardarPaciente() {
        String tipo = cmbTipoId.getValue();
        String numId = txtNumId.getText().trim();
        String nombre = txtNombre.getText().trim();
        String apellidos = txtApellidos.getText().trim();

        if (nombre.isEmpty() || apellidos.isEmpty()) {
            mostrarMensaje("Nombre y apellidos son obligatorios.", true);
            return;
        }

        if (!tipo.equals("OTROS") && numId.isEmpty()) {
            mostrarMensaje("Para NIF, NIE o Pasaporte el documento es obligatorio.", true);
            return;
        }

        // Si es OTROS y se deja vacío, se envía null a MySQL
        if (tipo.equals("OTROS") && numId.isEmpty()) {
            numId = null;
        }

        Paciente nuevo = new Paciente(
            tipo,
            numId,
            nombre,
            apellidos,
            txtEmail.getText().trim(),
            txtTelefono.getText().trim(),
            dpFechaNac.getValue(),
            txtSeguro.getText().trim(),
            txtObservaciones.getText().trim()
        );

        try {
            pacienteDAO.insertar(nuevo);
            mostrarMensaje("✅ Paciente guardado correctamente.", false);
            limpiarFormulario();
            cargarTabla(pacienteDAO.listarActivos());
        } catch (SQLIntegrityConstraintViolationException e) {
            mostrarMensaje("⚠️ Ya existe un paciente con ese número de identificación.", true);
        } catch (SQLException e) {
            mostrarMensaje("❌ Error al guardar: " + e.getMessage(), true);
        }
    }

    private void limpiarFormulario() {
        cmbTipoId.setValue("NIF");
        txtNumId.clear();
        txtNombre.clear();
        txtApellidos.clear();
        txtTelefono.clear();
        txtEmail.clear();
        dpFechaNac.setValue(null);
        txtSeguro.clear();
        txtObservaciones.clear();
    }

    //Para los mensajes mostrados por interfaz. True= rojo, false= verde
    private void mostrarMensaje(String texto, boolean esError) {
        lblMensaje.setStyle(esError ? "-fx-text-fill: #c1121f;" : "-fx-text-fill: #2a9d8f;");
        lblMensaje.setText(texto);
    }
}