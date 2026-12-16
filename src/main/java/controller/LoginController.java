package controller;

import java.io.IOException;
import java.sql.SQLException;

import com.mycompany.modelo.SesionUsuario;
import com.mycompany.servicios.AutenticacionServicio;
import com.mycompany.vista.Consola;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class LoginController {

    @FXML
    private Button btnLogin;

    @FXML
    private PasswordField pswContrasenia;

    @FXML
    private TextField txtUsuario;

    @FXML
    void iniciarSesion(ActionEvent event) {
    	introducirCredenciales(txtUsuario, pswContrasenia);
    }

    public static void introducirCredenciales(TextField usuario, PasswordField contrasenia) {
        if (usuario.isEmpty || contrasenia.isEmpty()) {
            System.out.println("Rellene ambos campos");
            return;
        }
        if Validador. {
            System.out.println("El usuario y la contraseña no pueden contener espacios en blanco");
            return;
        }
        try {
            SesionUsuario sesion = AutenticacionServicio.login(usuario, contrasenia);
            if (sesion == null) {
                System.out.println("Usuario o contraseña incorrecta");
            } else {
                System.out.println("Bienvenid@, " + sesion.getNombre());
            }
        } catch (IOException e) {
            System.out.println("Error de lectura");
        } catch (SQLException e) {
            System.out.println("Error en la base de datos");
        }
    }
}
