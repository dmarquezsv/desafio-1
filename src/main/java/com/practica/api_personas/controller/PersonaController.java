/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.practica.api_personas.controller;

import com.practica.api_personas.dto.PersonaDTO;
import com.practica.api_personas.model.Persona;
import com.practica.api_personas.service.PersonaService;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;

/**
 *
 * @author DMARQUEZ
 */
@RestController
@RequestMapping("/api/v1/personas")
@CrossOrigin(origins = "*")
public class PersonaController {

    private final PersonaService personaService;

    public PersonaController(PersonaService personaService) {
        this.personaService = personaService;
    }

    @GetMapping
    public ResponseEntity<List<Persona>> listar() {
        return ResponseEntity.ok(personaService.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> buscarPorId(@PathVariable Long id) {
        return personaService.buscarPorId(id).<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Persona no encontrada"));
    }

    @PostMapping
    public ResponseEntity<Persona> guardar(@RequestBody Persona persona) {
        Persona nueva = personaService.guardar(persona);
        return ResponseEntity.status(HttpStatus.CREATED).body(nueva);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Long id, @RequestBody Persona persona) {
        return personaService.actualizar(id, persona).<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Persona no encontrada"));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        boolean eliminado = personaService.eliminar(id);
        if (eliminado) {
            return ResponseEntity.ok("Persona Eliminado correctamente");
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Persona no encontrado");
    }

    @GetMapping("/buscar")
    public ResponseEntity<List<Persona>> buscarPorNombre(@RequestParam String nombre) {
        return ResponseEntity.ok(personaService.buscarPorNombre(nombre));
    }
    
    @GetMapping("/email")
    public ResponseEntity<List<PersonaDTO>> listar2() {
        return ResponseEntity.ok(personaService.buscarPorNombreEmail());
    }

}
