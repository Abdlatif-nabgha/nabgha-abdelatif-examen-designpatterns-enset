package com.bank.entities;


public class Colis {
    private final String reference;
    private final double poidsKg;

    public Colis(String reference, double poidsKg) {
        if (poidsKg <= 0) throw new IllegalArgumentException("Le poids doit être > 0");
        this.reference = reference;
        this.poidsKg = poidsKg;
    }
    public String getReference() { return reference; }
    public double getPoidsKg() { return poidsKg; }
}

