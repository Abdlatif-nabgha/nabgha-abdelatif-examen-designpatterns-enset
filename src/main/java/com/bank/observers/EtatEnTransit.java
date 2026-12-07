package com.bank.observers;

import com.bank.decorators.ElementTroncon;

public class EtatEnTransit implements EtatExpedition {
    @Override
    public void ajouterTroncon(Expedition expedition, ElementTroncon troncon) {
        throw new IllegalStateException("Modification interdite : expédition déjà en transit.");
    }

    @Override
    public void expedier(Expedition expedition) {
        throw new IllegalStateException("Expédition déjà en transit.");
    }

    @Override
    public void confirmerLivraison(Expedition expedition) {
        expedition.changerEtat(new EtatLivree());
    }

    @Override
    public String getName() {
        return "En transit";
    }
}
