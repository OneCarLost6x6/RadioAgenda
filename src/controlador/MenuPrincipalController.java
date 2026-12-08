package controlador;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import modelo.Usuario;

public class MenuPrincipalController {

	@FXML private Button btnCitas;
    @FXML private Button btnPacientes;
    @FXML private Button btnSalas;
    @FXML private Button btnUsuarios;
    @FXML private Button btnWorklist;
    @FXML private Label lblBienvenida;
    @FXML private Label lblUsuario;
    @FXML private StackPane panelContenido;
    
    private Usuario usuarioActual;

    // Este método lo llama LoginController justo al abrir la ventana
    public void rolUsuario(Usuario usuario) {
        this.usuarioActual = usuario;
        lblUsuario.setText("👤 " + usuario.getNombreCompleto() + "  |  Rol: " + usuario.getRol());
        lblBienvenida.setText("Bienvenido, " + usuario.getNombreCompleto() + ".\nElige una opción del menú izquierdo.");
        configurarPermisosPorRol(usuario.getRol());
    }
    
    private void ocultarBoton(Button b) {
        b.setVisible(false);
        b.setManaged(false);
    }

    private void mostrarBoton(Button b) {
        b.setVisible(true);
        b.setManaged(true);
    }
    
    private void configurarPermisosPorRol(String rol) {
        //Todos los botones ocultos
        ocultarBoton(btnPacientes);
        ocultarBoton(btnCitas);
        ocultarBoton(btnWorklist);
        ocultarBoton(btnSalas);
        ocultarBoton(btnUsuarios);

        switch (rol) {
            case "ADMIN":
                mostrarBoton(btnPacientes);
                mostrarBoton(btnCitas);
                mostrarBoton(btnWorklist);
                mostrarBoton(btnSalas);
                mostrarBoton(btnUsuarios);
                break;
            case "RECEPCION":
                mostrarBoton(btnPacientes);
                mostrarBoton(btnCitas);
                break;
            case "TECNICO":
                mostrarBoton(btnWorklist);
                mostrarBoton(btnSalas);
                break;
        }
    }

    //Dentro de StackPane aparecerán las siguientes ventanas
    private void cargarPantallas(String rutaFxml) {
        try {
            Parent vista = FXMLLoader.load(getClass().getResource(rutaFxml));
            panelContenido.getChildren().setAll(vista);
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    @FXML
    private void onAbrirCitas() {
        lblBienvenida.setText("📅 Agenda y Citas: próximamente...");
        panelContenido.getChildren().setAll(lblBienvenida);
        //Dejo comentado lo que pondré en siguientes entregas
        //cargarPantallaEnCentro("/vista/Citas.fxml");
    }
    
    @FXML
    private void onAbrirPacientes() {
        cargarPantallas("/vista/Pacientes.fxml");
    }

    @FXML
    private void onAbrirSalas() {
    	//cargarPantallaEnCentro("/vista/Salaspruebas.fxml");
    
    	/*Tengo que ver como modifico cargarPantallas para que siga teniendo en cuenta los roles.
    	Por ahora solo en SalasPruebas necesita saber el rol.*/
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/vista/SalasPruebas.fxml"));
            Parent vista = loader.load();

            SalasPruebasController controller = loader.getController();
            controller.rolUsuario(usuarioActual);

            panelContenido.getChildren().setAll(vista);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void onAbrirUsuarios() {
        lblBienvenida.setText("👥 Gestión de Usuarios: próximamente...");
        panelContenido.getChildren().setAll(lblBienvenida);
        //Dejo comentado lo que pondré en siguientes entregas
        //cargarPantallaEnCentro("/vista/Usuarios.fxml");
    }
    
    @FXML
    private void onAbrirWorklist() {
        lblBienvenida.setText("📋 Worlist: próximamente...");
        panelContenido.getChildren().setAll(lblBienvenida);
        //Dejo comentado lo que pondré en siguientes entregas
        //cargarPantallaEnCentro("/vista/Worklist.fxml");
    }

    @FXML
    private void onCerrarSesion() {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/vista/Login.fxml"));
            Stage stage = (Stage) lblUsuario.getScene().getWindow();
            stage.setTitle("RadioAgenda - Login");
            stage.setScene(new Scene(root));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}