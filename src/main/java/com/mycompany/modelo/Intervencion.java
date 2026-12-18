/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.modelo;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

/**
 *
 * @author PC06
 */

@Entity
@Table(name = "intervencion")
@PrimaryKeyJoinColumn(name = "id_cita")
@DiscriminatorValue("INTERVENCION")
public class Intervencion extends Cita{
    @Column(nullable = false)
    private int duracion; //minutos
    
    @Column(name = "id_enfermero", nullable = false)
    private Long idEnfermero; // siempre 1
    
    @Column(name = "id_cirujano1", nullable = false)
    private Long idCirujano1;

    @Column(name = "id_cirujano2")
    private Long idCirujano2;

    public Intervencion(){}

    public Intervencion(Long id, LocalDateTime fechaHora, String anotaciones, int duracion) {
        super(id, fechaHora, anotaciones);
        this.duracion = duracion;
    }

    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }

    public Long getIdEnfermero() {
        return idEnfermero;
    }

    public void setIdEnfermero(Long idEnfermero) {
        this.idEnfermero = idEnfermero;
    }

    public Long getIdCirujano1() {
        return idCirujano1;
    }

    public void setIdCirujano1(Long idCirujano1) {
        this.idCirujano1 = idCirujano1;
    }

    public Long getIdCirujano2() {
        return idCirujano2;
    }

    public void setIdCirujano2(Long idCirujano2) {
        this.idCirujano2 = idCirujano2;
    }

    @Override
    public String toString() {
        return "Intervencion{" + super.toString() + ", duracion=" + duracion + ", idEnfermero=" + idEnfermero + ", idCirujano1=" + idCirujano1 + ", idCirujano2=" + idCirujano2 + '}';
    }
}
