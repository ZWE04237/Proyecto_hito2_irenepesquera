package com.mycompany.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import com.mycompany.config.StageManager;
import com.mycompany.servicios.AutenticacionServicio;
import com.mycompany.view.FxmlView;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

@Component
public class InicioController {

    @Autowired
    @Lazy
    private StageManager stageManager;

    @Autowired
    private AutenticacionServicio autenticacionServicio;

    @FXML
    private Button btnLogout;

    @FXML
    private Label lblBienvenida;

    @FXML
    void initialize() {
        if (autenticacionServicio.haySesion()) {
            lblBienvenida.setText("Bienvenid@, " + autenticacionServicio.getSesion().getNombre() + " - " + autenticacionServicio.getSesion().getRol());
        }
    }

    @FXML
    void cerrarSesion(ActionEvent event) {
        autenticacionServicio.logout();
        stageManager.switchScene(FxmlView.LOGIN);
    }

}
