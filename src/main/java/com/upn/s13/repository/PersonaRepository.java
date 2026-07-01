package com.upn.s13.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.upn.s13.model.Persona;

@Repository
public interface PersonaRepository extends JpaRepository<Persona, Integer> {

	// JPQL
	@Query("SELECT p FROM Persona p "
			+ " WHERE p.nombre LIKE %:nombre%")
	List<Persona> buscarPorNombreJPQL(@Param("nombre") String nombre);

	// SQL Nativo MySQL
	@Query(value = "SELECT * FROM persona "
			+ " WHERE nombre LIKE CONCAT('%', :nombre, '%')", nativeQuery = true)
	List<Persona> buscarPorNombreSQL(@Param("nombre") String nombre);

}
