package com.bank.tarification;


public interface PolitiqueTarifaire {
    double calculerPrix(double poidsKg, double distanceKm);
}
