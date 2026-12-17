package controller;

import java.io.IOException;
import java.sql.SQLException;

import com.mycompany.modelo.SesionUsuario;
import com.mycompany.servicios.AutenticacionServicio;
import com.mycompany.servicios.Validador;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import config.StageManager;
import view.FxmlView;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

@Component
public class LoginController {

    @Autowired
    @Lazy
    private StageManager stageManager;

    @FXML
    private Button btnLogin;

    @FXML
    private PasswordField pswContrasenia;

    @FXML
    private TextField txtUsuario;

    @FXML
    void iniciarSesion(ActionEvent event) {
    	if (introducirCredenciales(txtUsuario, pswContrasenia)) {
    		stageManager.switchScene(FxmlView.USER);
    	}
    }

    public static boolean introducirCredenciales(TextField txtUsuario, PasswordField pswContrasenia) {
        String usuario = txtUsuario.getText();
        String contrasenia = pswContrasenia.getText();
        if (usuario.isEmpty() || contrasenia.isEmpty()) {
            System.out.println("Rellene ambos campos");
            return false;
        }
        if (!Validador.esCredencialValida(usuario) || !Validador.esCredencialValida(contrasenia)) {
            System.out.println("El usuario y la contraseña no pueden contener espacios en blanco");
            return false;
        }
        try {
            SesionUsuario sesion = AutenticacionServicio.login(usuario, contrasenia);
            if (sesion == null) {
                System.out.println("Usuario o contraseña incorrecta");
                return false;
            }
            System.out.println("Bienvenid@, " + sesion.getNombre() + " - " + sesion.getRol().toString());
            return true;
        } catch (IOException e) {
            System.out.println("Error de lectura");
        } catch (SQLException e) {
            System.out.println("Error en la base de datos");
        }
        return false;
    }
}
