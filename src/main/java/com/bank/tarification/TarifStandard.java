package com.bank.tarification;


public class TarifStandard implements PolitiqueTarifaire {
    @Override
    public double calculerPrix(double poidsKg, double distanceKm) {
        return 5 + 0.08 * distanceKm + 1.50 * poidsKg;
    }
}
