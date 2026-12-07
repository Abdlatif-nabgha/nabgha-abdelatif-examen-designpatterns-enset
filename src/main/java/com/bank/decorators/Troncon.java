package com.bank.decorators;

import com.bank.entities.Site;
import com.bank.tarification.PolitiqueTarifaire;


public class Troncon implements ElementTroncon {

    private final Site depart;
    private final Site arrivee;
    private final double distanceKm;
    private PolitiqueTarifaire politique;

    public Troncon(Site depart, Site arrivee, double distanceKm, PolitiqueTarifaire politique) {
        if (distanceKm < 0) throw new IllegalArgumentException("n'est pas possible");
        this.depart = depart;
        this.arrivee = arrivee;
        this.distanceKm = distanceKm;
        this.politique = politique;
    }
    public void setPolitique(PolitiqueTarifaire politique) {
        this.politique = politique;
    }

    @Override
    public double calculerCout(double poidsKg) {
        return politique.calculerPrix(poidsKg, distanceKm);
    }

    @Override
    public Site getDepart() {
        return depart;
    }

    @Override
    public Site getArrivee() {
        return arrivee;
    }

    @Override
    public double getDistanceKm() {
        return distanceKm;
    }
}
