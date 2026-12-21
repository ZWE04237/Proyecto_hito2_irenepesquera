/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.servicios;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mycompany.modelo.Alergia;
import com.mycompany.modelo.Historial;
import com.mycompany.modelo.HistorialAlergia;
import com.mycompany.modelo.Paciente;
import com.mycompany.repositorio.HistorialAlergiaRepository;
import com.mycompany.repositorio.HistorialRepository;
import com.mycompany.repositorio.PacienteRepository;

/**
 *
 * @author irene
 */
@Service
public class PacienteServicio {

    @Autowired
    private PacienteRepository pacienteRepository;

    @Autowired
    private HistorialRepository historialRepository;

    @Autowired
    private HistorialAlergiaRepository historialAlergiaRepository;

    @Autowired
    private AlergiaServicio alergiaServicio;

    @Transactional
    public void crear(Paciente paciente, String descripcionHistorial, List<Alergia> alergias) {
        pacienteRepository.save(paciente);
        Historial historial = new Historial(null, descripcionHistorial);
        historial.setIdPaciente(paciente.getId());
        historialRepository.save(historial);
        guardarAlergias(historial.getNumHistorial(), alergias);
        historial.setAlergias(new ArrayList<>(alergias));
        paciente.setHistorial(historial);
        paciente.setIdHistorial(historial.getNumHistorial());
    }

    @Transactional
    public void modificar(Paciente paciente) {
        Historial historial = paciente.getHistorial();
        pacienteRepository.save(paciente);
        historialRepository.save(historial);
        historialAlergiaRepository.borrarPorHistorial(historial.getNumHistorial());
        guardarAlergias(historial.getNumHistorial(), historial.getAlergias());
    }

    private void guardarAlergias(Long numHistorial, List<Alergia> alergias) {
        for (Alergia a : alergias) {
            historialAlergiaRepository.save(new HistorialAlergia(null, numHistorial, a.getId()));
        }
    }

    // idExcluir es el propio paciente al modificar
    public boolean existeNifnie(String nifnie, Long idExcluir) {
        if (idExcluir == null) {
            return pacienteRepository.existsByNifnie(nifnie);
        }
        return pacienteRepository.existsByNifnieAndIdNot(nifnie, idExcluir);
    }

    public Paciente buscarPorNifnie(String nifnie, List<Long> alergiasNoEncontradas) {
        Paciente paciente = pacienteRepository.findByNifnie(nifnie);
        if (paciente != null) {
            cargarHistorial(paciente, alergiasNoEncontradas);
        }
        return paciente;
    }

    public List<Paciente> buscar(String nombre, String telefono, String email, String nifnie,
            List<Long> alergiasNoEncontradas) {
        List<Paciente> pacientes = pacienteRepository.buscar(filtro(nombre), filtro(telefono), filtro(email),
                nifnie == null || nifnie.isBlank() ? null : nifnie.trim().toUpperCase());
        for (Paciente p : pacientes) {
            cargarHistorial(p, alergiasNoEncontradas);
        }
        return pacientes;
    }

    private String filtro(String valor) {
        return valor == null || valor.isBlank() ? null : valor.trim();
    }

    private void cargarHistorial(Paciente paciente, List<Long> alergiasNoExisten) {
        Historial historial = historialRepository.findByIdPaciente(paciente.getId());
        if (historial == null) {
            return;
        }
        ArrayList<Alergia> alergias = new ArrayList<>();
        for (HistorialAlergia ha : historialAlergiaRepository.findByIdHistorialOrderByIdAlergia(historial.getNumHistorial())) {
            try {
                Alergia alergia = alergiaServicio.buscarPorId(ha.getIdAlergia());
                if (alergia != null) {
                    alergias.add(alergia);
                } else {
                    alergiasNoExisten.add(ha.getIdAlergia());
                }
            } catch (IOException | ClassNotFoundException e) {
                alergiasNoExisten.add(ha.getIdAlergia());
            }
        }
        historial.setAlergias(alergias);
        paciente.setHistorial(historial);
        paciente.setIdHistorial(historial.getNumHistorial());
    }
}
