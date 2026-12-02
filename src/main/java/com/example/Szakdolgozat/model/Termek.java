package com.example.Szakdolgozat.model;

import jakarta.persistence.*;

@Entity
@Table(name = "termekek")
public class Termek {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nev;
    private String leiras;
    private double ar;
    private String kepUtvonal;
    private String fajta;
    private String tipus;

    public Termek() {
    }

    public Termek(String nev, String leiras, double ar, String kepUtvonal) {
        this.nev = nev;
        this.leiras = leiras;
        this.ar = ar;
        this.kepUtvonal = kepUtvonal;
        this.fajta = "";
        this.tipus = "";
    }

    public String getFajta() {
        return fajta;
    }

    public void setFajta(String fajta) {
        this.fajta = fajta;
    }

    public String getTipus() {
        return tipus;
    }

    public void setTipus(String tipus) {
        this.tipus = tipus;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNev() {
        return nev;
    }

    public void setNev(String nev) {
        this.nev = nev;
    }

    public String getLeiras() {
        return leiras;
    }

    public void setLeiras(String leiras) {
        this.leiras = leiras;
    }

    public double getAr() {
        return ar;
    }

    public void setAr(double ar) {
        this.ar = ar;
    }

    public String getKepUtvonal() {
        return kepUtvonal;
    }


    public void setKepUtvonal(String kepUtvonal) {
        this.kepUtvonal = kepUtvonal;
    }
}