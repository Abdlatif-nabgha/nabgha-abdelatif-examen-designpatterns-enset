package com.bank.decorators;


import com.bank.entities.Site;

public interface ElementTroncon {

    double calculerCout(double poidsKg);
    Site getDepart();
    Site getArrivee();
    double getDistanceKm();
}
