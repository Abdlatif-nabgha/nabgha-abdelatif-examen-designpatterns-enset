package com.bank.observers;

import com.bank.decorators.ElementTroncon;
import com.bank.entities.Colis;

import java.util.ArrayList;
import java.util.List;


public class Expedition implements IExpedition {
    private final Colis colis;
    private final List<ElementTroncon> itineraires = new ArrayList<>();
    private final List<ExpeditionObserver> observers = new ArrayList<>();
    private EtatExpedition etat;

    public Expedition(Colis colis) {
        this.colis = colis;
    }
    @Override
    public void ajouterTroncon(ElementTroncon troncon) {

    }

    @Override
    public void expedier() {

    }

    @Override
    public void confirmerLivraison() {

    }

    @Override
    public double estimerCout() {
        return 0;
    }

    @Override
    public String getNomEtat() {
        return "";
    }
}
