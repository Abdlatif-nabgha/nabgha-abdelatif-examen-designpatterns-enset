package com.bank.decorators;


import com.bank.model.Site;

public interface ElementTroncon {

    double calculerCout(double poidsKg);
    Site getDepart();
    Site getArrivee();
    double getDistanceKm();
}
