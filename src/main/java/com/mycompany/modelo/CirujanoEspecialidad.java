package com.mycompany.modelo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

/**
 *
 * @author irene
 */

@Entity
@Table(name = "cirujano_especialidad", uniqueConstraints = @UniqueConstraint(columnNames = {"id_cirujano", "id_especialidad"}))
public class CirujanoEspecialidad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", updatable = false, nullable = false)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_cirujano", nullable = false)
    private Cirujano cirujano;

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_especialidad", nullable = false)
    private Especialidad especialidad;

    public CirujanoEspecialidad() {}

    public CirujanoEspecialidad(Cirujano cirujano, Especialidad especialidad) {
        this.cirujano = cirujano;
        this.especialidad = especialidad;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Cirujano getCirujano() {
        return cirujano;
    }

    public void setCirujano(Cirujano cirujano) {
        this.cirujano = cirujano;
    }

    public Especialidad getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(Especialidad especialidad) {
        this.especialidad = especialidad;
    }

    @Override
    public String toString() {
        return "CirujanoEspecialidad{" + "id=" + id + ", idCirujano=" + (cirujano == null ? null : cirujano.getId()) + ", especialidad=" + especialidad + '}';
    }
}
