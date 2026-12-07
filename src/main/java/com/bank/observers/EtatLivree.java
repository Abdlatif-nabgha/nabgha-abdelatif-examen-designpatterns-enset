package com.bank.observers;

import com.bank.decorators.ElementTroncon;

public class EtatLivree implements EtatExpedition {
    @Override
    public void ajouterTroncon(Expedition expedition, ElementTroncon troncon) {
        throw new IllegalStateException("Modification interdite : expédition déjà livrée.");
    }

    @Override
    public void expedier(Expedition expedition) {
        throw new IllegalStateException("Expédition déjà livrée.");
    }

    @Override
    public void confirmerLivraison(Expedition expedition) {
        throw new IllegalStateException("Expédition déjà livrée.");
    }

    @Override
    public String getName() {
        return "Livrée";
    }
}
