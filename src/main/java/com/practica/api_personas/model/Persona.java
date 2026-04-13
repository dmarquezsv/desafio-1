/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.practica.api_personas.model;

import jakarta.persistence.*;

/**
 *
 * @author DMARQUEZ
 */
@Entity
@Table(name = "personas")
public class Persona {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String names;
    
    @Column(nullable = false)
    private String lastnames;
    
    @Column(nullable = false , unique = true)
    private String email;
    
    @Column(nullable = false)
    private Integer years;
    
    @Column(nullable = false)
    private String phote;

    public Persona() {
    }

    public Persona(Long id, String names, String lastnames, String email, Integer years, String phote) {
        this.id = id;
        this.names = names;
        this.lastnames = lastnames;
        this.email = email;
        this.years = years;
        this.phote = phote;
    }

   

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNames() {
        return names;
    }

    public void setNames(String names) {
        this.names = names;
    }

    public String getLastnames() {
        return lastnames;
    }

    public void setLastnames(String lastnames) {
        this.lastnames = lastnames;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Integer getYears() {
        return years;
    }

    public void setYears(Integer years) {
        this.years = years;
    }
    
    public String getPhote() {
        return phote;
    }

    public void setPhote(String phote) {
        this.phote = phote;
    }
    
    
}
