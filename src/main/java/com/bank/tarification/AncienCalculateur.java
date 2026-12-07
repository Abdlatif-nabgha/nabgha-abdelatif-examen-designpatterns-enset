package com.bank.tarification;


// b) Réutiliser un ancien calculateur
public class AncienCalculateur {

    public long prixCentimes(int poidsGrammes, double distanceKm) {
        return Math.round((400 + 7 * distanceKm + 0.14 * poidsGrammes));
    }
}
