package com.example.Szakdolgozat.model;

public class Kosar {

    private int mennyiseg;
    private Termek termek;

    public Kosar(int mennyiseg, Termek termek) {
        this.mennyiseg = mennyiseg;
        this.termek = termek;
    }

    public int getMennyiseg() {
        return mennyiseg;
    }

    public void setMennyiseg(int mennyiseg) {
        this.mennyiseg = mennyiseg;
    }

    public Termek getTermek() {
        return termek;
    }

    public void setTermek(Termek termek) {
        this.termek = termek;
    }

    public double getOsszeg() {
        return termek.getAr() * mennyiseg;
    }
}