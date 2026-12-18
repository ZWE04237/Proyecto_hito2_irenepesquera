package com.mycompany.controller;

import org.springframework.stereotype.Component;

import com.mycompany.servicios.AutenticacionServicio;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

@Component
public class InicioController {

    @FXML
    private Button btnLogout;

    @FXML
    private Label lblBienvenida;

    @FXML
    void initialize() {
        if (AutenticacionServicio.haySesion()) {
            lblBienvenida.setText("Bienvenid@, " + AutenticacionServicio.getSesion().getNombre() + " - " + AutenticacionServicio.getSesion().getRol());
        }
    }

}
