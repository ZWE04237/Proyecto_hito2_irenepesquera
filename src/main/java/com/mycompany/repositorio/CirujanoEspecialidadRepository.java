package com.mycompany.repositorio;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mycompany.modelo.CirujanoEspecialidad;

@Repository
public interface CirujanoEspecialidadRepository extends JpaRepository<CirujanoEspecialidad, Long> {

    List<CirujanoEspecialidad> findByCirujanoId(Long idCirujano);
}
