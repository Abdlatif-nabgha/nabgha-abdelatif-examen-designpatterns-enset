package com.bank.observers;

import com.bank.decorators.ElementTroncon;


public class EtatPreparation implements EtatExpedition{
    @Override
    public void ajouterTroncon(Expedition expedition, ElementTroncon troncon) {
        expedition.internalAjouterTroncon(troncon);
    }

    @Override
    public void expedier(Expedition expedition) {
        if (!expedition.isItineraireValide()) {
            throw new IllegalStateException("Itinéraire invalide ou vide : impossible d'expédier.");
        }
        expedition.changerEtat(new EtatEnTransit());
    }

    @Override
    public void confirmerLivraison(Expedition expedition) {
        throw new IllegalStateException("Impossible de livrer une expédition en préparation.");
    }

    @Override
    public String getName() {
        return "En préparation";
    }
}
