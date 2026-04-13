/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.practica.api_personas.service;

import com.practica.api_personas.dto.PersonaDTO;
import com.practica.api_personas.model.Persona;
import com.practica.api_personas.repository.PersonaRepository;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

/**
 *
 * @author DMARQUEZ
 */
@Service
public class PersonaService {

    private PersonaRepository personaRepository;

    public PersonaService(PersonaRepository personaRepository) {
        this.personaRepository = personaRepository;
    }

    public List<Persona> listar() {
        return personaRepository.findAll();
    }

    public Optional<Persona> buscarPorId(Long id) {
        return personaRepository.findById(id);
    }

    public Persona guardar(Persona persona) {
        return personaRepository.save(persona);
    }

    public Optional<Persona> actualizar(Long id, Persona datos) {
        return personaRepository.findById(id).map(persona -> {
            persona.setNames(datos.getNames());
            persona.setLastnames(datos.getLastnames());
            persona.setEmail(datos.getEmail());
            persona.setYears(datos.getYears());
            persona.setPhote(datos.getPhote());
            return personaRepository.save(persona);
        });
    }

    public boolean eliminar(Long id) {
        if (personaRepository.existsById(id)) {
            personaRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public List<Persona> buscarPorNombre(String nombre) {
        return personaRepository.buscarPorNombre(nombre);
    }
    
       public List<PersonaDTO> buscarPorNombreEmail() {
        return personaRepository.listarNombreEmail();
    }
    
    

}
