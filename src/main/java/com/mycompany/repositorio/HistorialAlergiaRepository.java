package com.mycompany.repositorio;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.mycompany.modelo.HistorialAlergia;

@Repository
public interface HistorialAlergiaRepository extends JpaRepository<HistorialAlergia, Long> {

    List<HistorialAlergia> findByIdHistorialOrderByIdAlergia(Long idHistorial);

    @Modifying
    @Query("delete from HistorialAlergia h where h.idHistorial = :idHistorial")
    void borrarPorHistorial(@Param("idHistorial") Long idHistorial);
}
