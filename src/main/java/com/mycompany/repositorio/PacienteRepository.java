package com.mycompany.repositorio;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.mycompany.modelo.Paciente;

@Repository
public interface PacienteRepository extends JpaRepository<Paciente, Long> {
    Paciente findByNifnie(String nifnie);
    boolean existsByNifnie(String nifnie);
    boolean existsByNifnieAndIdNot(String nifnie, Long id);

    @Query("select p from Paciente p where (:nombre is null or p.nombre = :nombre) "
            + "and (:telefono is null or p.telefono = :telefono) "
            + "and (:email is null or p.email = :email) "
            + "and (:nifnie is null or p.nifnie = :nifnie) "
            + "order by p.nombre")
    List<Paciente> buscar(@Param("nombre") String nombre, @Param("telefono") String telefono,
            @Param("email") String email, @Param("nifnie") String nifnie);
}
