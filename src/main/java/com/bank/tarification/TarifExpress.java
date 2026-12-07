package com.bank.tarification;


public class TarifExpress implements PolitiqueTarifaire {
    @Override
    public double calculerPrix(double poidsKg, double distanceKm) {
        return 10 + 0.12 * distanceKm + 2 * poidsKg;
    }
}
