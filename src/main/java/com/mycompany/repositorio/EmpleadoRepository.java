package com.mycompany.repositorio;

/**
* Clase EmpleadoRepository.java
*
* @author Irene Pesquera García
* @version 1.0
*/

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mycompany.modelo.Empleado;

public class EmpleadoRepository {
	
	@Repository
	public interface UserRepository extends JpaRepository<Empleado, Long> {
		Empleado findByEmail(String email);
	}

}
