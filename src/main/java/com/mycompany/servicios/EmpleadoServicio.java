package com.mycompany.servicios;

import com.mycompany.dao.EmpleadoDAO;
import com.mycompany.modelo.Empleado;
import java.sql.SQLException;

/**
 *
 * @author irene
 */
public class EmpleadoServicio {
    private static final EmpleadoDAO empleadoDAO = new EmpleadoDAO();

    public static void registrar(Empleado empleado) throws SQLException {
        empleadoDAO.insertar(empleado);
    }

    public static boolean existeNifnie(String nifnie) throws SQLException {
        return empleadoDAO.existeNifnie(nifnie);
    }

    public static Empleado verFicha(String usuario) throws SQLException {
        return empleadoDAO.buscarPorUsuario(usuario);
    }
}

// Transiente: Cuando objeto java sin id aún se está creando y no existe en la BD. No persistido de manera directa
// Optional<X> significa que puede ser vacío. En consulta todas las condiciones false. Lo devuelve findByX()