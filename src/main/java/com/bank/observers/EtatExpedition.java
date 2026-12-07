package com.bank.observers;


import com.bank.decorators.ElementTroncon;

public interface EtatExpedition {
    void ajouterTroncon(Expedition expedition, ElementTroncon elementTroncon);
    void expedier(Expedition ex);
    void confirmerLivraison(Expedition ex);
    String getName();
}
