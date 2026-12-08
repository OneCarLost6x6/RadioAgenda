package controlador;

import dao.UsuarioDAO;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import modelo.Usuario; 

public class LoginController {

    @FXML private TextField txtUsuario;
    @FXML private PasswordField txtContraseña;
    @FXML private Label lblError;

    private final UsuarioDAO usuarioDAO = new UsuarioDAO();

    @FXML
    private void onIniciarSesion(ActionEvent event) {
    	//Leer usuario y contraseña escritos. Usuario puede tener espacios antes o después.
        String user = txtUsuario.getText().trim();
        String pass = txtContraseña.getText();

        if (user.isEmpty() || pass.isEmpty()) {
            lblError.setStyle("-fx-text-fill: red;");
            lblError.setText("Introduce usuario y contraseña.");
            return;
        }

        Usuario logueado = usuarioDAO.login(user, pass);

        if (logueado != null) {
            try {
            	
            	//Pasar a la pantalla Menú Principal si usuario y contraseña son correctos
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/vista/MenuPrincipal.fxml"));
                Parent root = loader.load();

                MenuPrincipalController controller = loader.getController();
                controller.rolUsuario(logueado);

                Stage stage = (Stage) txtUsuario.getScene().getWindow();
                stage.setTitle("RadioAgenda - Menu Principal");
                stage.setScene(new Scene(root));
                
            } catch (Exception e) {
                e.printStackTrace();
                lblError.setStyle("-fx-text-fill: red;");
                lblError.setText("Error al cargar el menú principal.");
            }
            
        } else {
            lblError.setStyle("-fx-text-fill: red;");
            lblError.setText("Usuario o contraseña incorrectos.");
        }
    }
}