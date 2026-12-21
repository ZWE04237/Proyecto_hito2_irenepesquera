package com.mycompany.servicios;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mycompany.modelo.Empleado;
import com.mycompany.modelo.Especialidad;
import com.mycompany.repositorio.EmpleadoRepository;
import com.mycompany.repositorio.EspecialidadRepository;

/**
 *
 * @author irene
 */
@Service
public class EmpleadoServicio {

    @Autowired
    private EmpleadoRepository empleadoRepository;

    @Autowired
    private EspecialidadRepository especialidadRepository;

    @Transactional
    public Empleado registrar(Empleado empleado) {
        return empleadoRepository.save(empleado);
    }

    public boolean existeNifnie(String nifnie) {
        return empleadoRepository.existsByNifnie(nifnie);
    }

    public Empleado verFicha(String usuario) {
        return empleadoRepository.findByUsuario(usuario);
    }

    public List<Especialidad> listarEspecialidades() {
        return especialidadRepository.findAllByOrderByIdAsc();
    }
}

// Transiente: Cuando objeto java sin id aún se está creando y no existe en la BD. No persistido de manera directa
// Optional<X> significa que puede ser vacío. En consulta todas las condiciones false. Lo devuelve findByX()
