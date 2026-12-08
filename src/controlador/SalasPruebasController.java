package controlador;

import dao.SalaDAO;
import dao.TipoPruebaDAO;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import modelo.Sala;
import modelo.TipoPrueba;
import modelo.Usuario;

import java.time.LocalTime;

public class SalasPruebasController {

    @FXML private TableView<Sala> tablaSalas;
    @FXML private TableColumn<Sala, String> colSalaNombre;
    @FXML private TableColumn<Sala, String> colSalaModalidad;
    @FXML private TableColumn<Sala, LocalTime> colSalaApertura;
    @FXML private TableColumn<Sala, LocalTime> colSalaCierre;

    @FXML private TextField txtBuscarPrueba;
    @FXML private TableView<TipoPrueba> tablaPruebas;
    @FXML private TableColumn<TipoPrueba, String> colPruebaNombre;
    @FXML private TableColumn<TipoPrueba, String> colPruebaModalidad;
    @FXML private TableColumn<TipoPrueba, Integer> colPruebaDuracion;
    @FXML private TableColumn<TipoPrueba, String> colPruebaPrep;

    @FXML private Label lblMensajePrueba;
    @FXML private HBox hbCambiarPrueba;

    private final TipoPruebaDAO tipoPruebaDAO = new TipoPruebaDAO();

    @FXML
    public void initialize() {
        colSalaNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colSalaModalidad.setCellValueFactory(new PropertyValueFactory<>("modalidad"));
        colSalaApertura.setCellValueFactory(new PropertyValueFactory<>("horaApertura"));
        colSalaCierre.setCellValueFactory(new PropertyValueFactory<>("horaCierre"));

        colPruebaNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colPruebaModalidad.setCellValueFactory(new PropertyValueFactory<>("modalidad"));
        colPruebaDuracion.setCellValueFactory(new PropertyValueFactory<>("duracionMinutos"));
        colPruebaPrep.setCellValueFactory(new PropertyValueFactory<>("preparacion"));

        tablaSalas.setItems(FXCollections.observableArrayList(new SalaDAO().listarActivas()));
        tablaPruebas.setItems(FXCollections.observableArrayList(tipoPruebaDAO.listarActivas()));
        
        hbCambiarPrueba.setVisible(false);
        hbCambiarPrueba.setManaged(false);
    }

    // Lo llama MenuPrincipalController para ocultar los botones si NO es ADMIN
    public void rolUsuario(Usuario usuario) {
        boolean esAdmin = (usuario != null && "ADMIN".equals(usuario.getRol()));
        hbCambiarPrueba.setVisible(esAdmin);
        hbCambiarPrueba.setManaged(esAdmin);
    }
    
    @FXML
    private void onBuscarPrueba() {
    	String filtro = txtBuscarPrueba.getText().trim();       
    	tablaPruebas.setItems(FXCollections.observableArrayList(tipoPruebaDAO.buscar(filtro)));

    }

    @FXML
    private void onVerTodasPruebas() {
        txtBuscarPrueba.clear();
        tablaPruebas.setItems(FXCollections.observableArrayList(tipoPruebaDAO.listarActivas()));
    }
    
    
    //Estas tres acciones se crearán más delante.
    @FXML
    private void onNuevaPrueba() {
        lblMensajePrueba.setStyle("-fx-text-fill: #1b4965;");
        lblMensajePrueba.setText("🔧 Crear prueba: próximamente...");
    }
    
    @FXML
    private void onModificarPrueba() {
        lblMensajePrueba.setStyle("-fx-text-fill: #1b4965;");
        lblMensajePrueba.setText("🔧 Modificar prueba: próximamente...");
    }
    
    @FXML
    private void onEliminarPrueba() {
        lblMensajePrueba.setStyle("-fx-text-fill: #1b4965;");
        lblMensajePrueba.setText("🔧 Eliminar prueba: próximamente...");
    }
}