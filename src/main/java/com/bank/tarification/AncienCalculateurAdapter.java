package com.bank.tarification;


public class AncienCalculateurAdapter implements PolitiqueTarifaire {

    private final AncienCalculateur ancienCalculateur;
    public AncienCalculateurAdapter(AncienCalculateur ancienCalculateur) {
        this.ancienCalculateur = ancienCalculateur;
    }

    @Override
    public double calculerPrix(double poidsKg, double distanceKm) {
        int poidsGrammes = (int) Math.round(poidsKg * 1000.00);
        long centimes = ancienCalculateur.prixCentimes(poidsGrammes, distanceKm);
        return (double) centimes / 100;
    }
}
