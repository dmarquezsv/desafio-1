/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.practica.api_personas.repository;

import com.practica.api_personas.dto.PersonaDTO;
import com.practica.api_personas.model.Persona;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

/**
 *
 * @author DMARQUEZ
 */
@Repository
public interface PersonaRepository extends JpaRepository<Persona, Long> {

    @Query(value = "SELECT * FROM personas WHERE names LIKE %:nombre%", nativeQuery = true)
    List<Persona> buscarPorNombre(@Param("nombre") String nombre);

    @Query(value = "SELECT names, email FROM personas", nativeQuery = true)
    List<PersonaDTO> listarNombreEmail();
}
