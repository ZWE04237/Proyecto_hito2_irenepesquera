/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.servicios;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.mycompany.modelo.Cirujano;
import com.mycompany.modelo.Empleado;
import com.mycompany.modelo.Enfermeria;
import com.mycompany.modelo.SesionUsuario;
import com.mycompany.modelo.SesionUsuario.TipoUsuario;
import com.mycompany.repositorio.EmpleadoRepository;

/**
 *
 * @author irene
 */
@Service
public class AutenticacionServicio {

    @Autowired
    private EmpleadoRepository empleadoRepository;

    @Value("${admin.usuario}")
    private String adminUsuario;

    @Value("${admin.password}")
    private String adminPassword;

    private SesionUsuario sesion;

    public SesionUsuario login(String usuario, String contrasenia) {
        // Primero admin
        if (usuario.equals(adminUsuario) && contrasenia.equals(adminPassword)) {
            return sesion = new SesionUsuario(usuario, "Administrador", TipoUsuario.ADMIN);
        }
        // Resto de perfiles
        Empleado empleado = empleadoRepository.findByUsuario(usuario);
        if (empleado == null || !contrasenia.equals(empleado.getPassword())) {
            return null;
        }
        return sesion = new SesionUsuario(usuario, empleado.getNombre() + " " + empleado.getApellidos(), determinarRol(empleado));
    }

    public TipoUsuario determinarRol(Empleado empleado) {
        if (empleado instanceof Enfermeria) {
            return TipoUsuario.ENFERMERIA;
        } else if (empleado instanceof Cirujano) {
            return TipoUsuario.CIRUJANO;
        }
        return TipoUsuario.SECRETARIADO;
    }

    public void logout() {
        sesion = null;
    }

    public boolean isSecretariado() {
        return sesion != null && (sesion.getRol() == TipoUsuario.SECRETARIADO || sesion.getRol() == TipoUsuario.ADMIN);
    }

    public boolean isEnfermeria() {
        return sesion != null && (sesion.getRol() == TipoUsuario.ENFERMERIA || sesion.getRol() == TipoUsuario.ADMIN);
    }

    // De momento sin admin. Admin no es empleado, no debería ver su ficha
    // Cuando metan CU que también haga admin --> puedeHacerX() = isCirujano || isAdmin
    public boolean isCirujano() {
        return sesion != null && sesion.getRol() == TipoUsuario.CIRUJANO;
    }

    // Sin uso ahora
    public boolean isAdmin() {
        return sesion != null && sesion.getRol() == TipoUsuario.ADMIN;
    }

    public boolean existeUsuario(String username) {
        return username.equals(adminUsuario) || empleadoRepository.existsByUsuario(username);
    }

    public SesionUsuario getSesion() {
        return sesion;
    }

    public boolean haySesion() {
        return sesion != null;
    }
}
