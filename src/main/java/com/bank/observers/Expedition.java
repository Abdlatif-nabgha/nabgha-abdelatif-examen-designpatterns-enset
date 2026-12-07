package com.bank.observers;

import com.bank.decorators.ElementTroncon;
import com.bank.entities.Colis;

import java.util.ArrayList;
import java.util.List;


public class Expedition implements IExpedition {
    private final Colis colis;
    private final List<ElementTroncon> itineraire = new ArrayList<>();
    private final List<ExpeditionObserver> observers = new ArrayList<>();
    private EtatExpedition etat;

    public Expedition(Colis colis) {
        this.colis = colis;
        this.etat = new EtatPreparation();
    }

    @Override
    public void ajouterTroncon(ElementTroncon troncon) {
        etat.ajouterTroncon(this, troncon);
    }

    @Override
    public void expedier() {
        etat.expedier(this);
    }

    @Override
    public void confirmerLivraison() {
        etat.confirmerLivraison(this);
    }

    @Override
    public double estimerCout() {
        if (!isItineraireValide()) {
            throw new IllegalStateException("Itinéraire invalide pour l'estimation.");
        }

        double cout = 0;
        for (ElementTroncon troncon : itineraire) {
            cout += troncon.calculerCout(colis.getPoidsKg());
        }
        return cout;
    }

    @Override
    public String getNomEtat() {
        return etat.getName();
    }

    public void addObserver(ExpeditionObserver observer) {
        observers.add(observer);
    }

    public void removeObserver(ExpeditionObserver observer) {
        observers.remove(observer);
    }

    void changerEtat(EtatExpedition nouvelEtat) {
        String ancienNom = etat.getName();
        etat = nouvelEtat;
        for (ExpeditionObserver observer : observers) {
            observer.actualiser(this, ancienNom, nouvelEtat.getName());
        }
    }

    void internalAjouterTroncon(ElementTroncon troncon) {
        if (!itineraire.isEmpty()) {
            ElementTroncon dernierTroncon = itineraire.get(itineraire.size() - 1);
            if (!dernierTroncon.getArrivee().equals(troncon.getDepart())) {
                throw new IllegalArgumentException(
                        "Continuité rompue : le départ doit correspondre à l'arrivée précédente.");
            }
        }
        itineraire.add(troncon);
    }

    public boolean isItineraireValide() {
        if (itineraire.isEmpty()) {
            return false;
        }
        for (int i = 0; i < itineraire.size() - 1; i++) {
            if (!itineraire.get(i).getArrivee().equals(itineraire.get(i + 1).getDepart())) {
                return false;
            }
        }
        return true;
    }
}
