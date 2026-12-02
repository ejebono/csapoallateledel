package com.example.Szakdolgozat.model;

import jakarta.persistence.*;

@Entity
@Table(name = "Elerhetoseg")
public class Elerhetoseg {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String teljesnev;
    private String eleremail;
    private String targy;
    private String uzenet;

    public Elerhetoseg() {
    }

    public Elerhetoseg(Long id, String teljesnev, String eleremail, String targy, String uzenet) {
        this.id = id;
        this.teljesnev = teljesnev;
        this.eleremail = eleremail;
        this.targy = targy;
        this.uzenet = uzenet;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTeljesnev() {
        return teljesnev;
    }

    public void setTeljesnev(String teljesnev) {
        this.teljesnev = teljesnev;
    }

    public String getEleremail() {
        return eleremail;
    }

    public void setEleremail(String eleremail) {
        this.eleremail = eleremail;
    }

    public String getTargy() {
        return targy;
    }

    public void setTargy(String targy) {
        this.targy = targy;
    }

    public String getUzenet() {
        return uzenet;
    }

    public void setUzenet(String uzenet) {
        this.uzenet = uzenet;
    }
}