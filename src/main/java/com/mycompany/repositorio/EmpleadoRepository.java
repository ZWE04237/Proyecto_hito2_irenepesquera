package com.mycompany.repositorio;
/*
* @author Irene Pesquera García
* @version 1.0
*/

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mycompany.modelo.Empleado;

@Repository
public interface EmpleadoRepository extends JpaRepository<Empleado, Long> {
	Empleado findByUsuarioAndPassword(String usuario, String password);
	Empleado findByUsuario(String usuario);
	boolean existsByUsuario(String usuario); // Coste computacional menor que findBy
	boolean existsByNifnie(String nifnie);
}
