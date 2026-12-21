package com.mycompany.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

import com.mycompany.config.StageManager;
import com.mycompany.modelo.SesionUsuario;
import com.mycompany.servicios.AutenticacionServicio;
import com.mycompany.servicios.Validador;
import com.mycompany.view.FxmlView;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

@Component
public class LoginController {

    @Autowired
    @Lazy
    private StageManager stageManager;

    @Autowired
    private AutenticacionServicio autenticacionServicio;

    @FXML
    private Button btnLogin;

    @FXML
    private PasswordField pswContrasenia;

    @FXML
    private TextField txtUsuario;

    @FXML
    void iniciarSesion(ActionEvent event) {
        if (autenticar(txtUsuario.getText(), pswContrasenia.getText())) {
            stageManager.switchScene(FxmlView.USER);
        }
    }

    public boolean autenticar(String usuario, String contrasenia) {
        if (usuario == null || contrasenia == null || usuario.isEmpty() || contrasenia.isEmpty()) {
            mostrarError("Rellene ambos campos");
            return false;
        }
        if (!Validador.esCredencialValida(usuario) || !Validador.esCredencialValida(contrasenia)) {
            mostrarError("El usuario y la contraseña no pueden contener espacios en blanco");
            return false;
        }
        try {
            SesionUsuario sesion = autenticacionServicio.login(usuario, contrasenia);
            if (sesion == null) {
                mostrarError("Usuario o contraseña incorrecta");
                return false;
            }
            return true;
        } catch (DataAccessException e) {
            mostrarError("Error en la base de datos");
        }
        return false;
    }

    private void mostrarError(String mensaje) {
        Alert alerta = new Alert(AlertType.ERROR);
        alerta.setTitle("Error de inicio de sesión");
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}
