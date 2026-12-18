/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.modelo;

import jakarta.persistence.CascadeType;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author PC06
 */

@Entity
@Table(name = "cirujano")
@PrimaryKeyJoinColumn(name = "id_empleado")
@DiscriminatorValue("CIRUJANO")
public class Cirujano extends Empleado{
    @OneToMany(mappedBy = "cirujano", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    private List<CirujanoEspecialidad> especialidades = new ArrayList<>();

    public Cirujano(){};

    public Cirujano(String nombre, String apellidos, String telefono, String email, String nifnie, String direccion) {
        super(nombre, apellidos, telefono, email, nifnie, direccion);
    }

    public List<CirujanoEspecialidad> getEspecialidades() {
        return especialidades;
    }

    public void setEspecialidades(List<CirujanoEspecialidad> especialidades) {
        this.especialidades = especialidades;
    }

    public void addEspecialidad(Especialidad especialidad) {
        especialidades.add(new CirujanoEspecialidad(this, especialidad));
    }

    @Override
    public String toString() {
        return "Cirujano{" + super.toString() + ", especialidades=" + especialidades + '}';
    }


}
