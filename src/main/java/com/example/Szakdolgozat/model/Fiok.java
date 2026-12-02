package com.example.Szakdolgozat.model;

import jakarta.persistence.*;

@Entity
@Table(name = "Fiok")
public class Fiok {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String email;
    private String jelszo;

    public Fiok() {
    }
    public Fiok(String email, String jelszo) {
        this.email = email;
        this.jelszo = jelszo;
    }

    public Long getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public String getJelszo() {
        return jelszo;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setJelszo(String jelszo) {
        this.jelszo = jelszo;
    }
}
