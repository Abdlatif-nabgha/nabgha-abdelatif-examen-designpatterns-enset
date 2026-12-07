package com.bank.observers;


import com.bank.decorators.ElementTroncon;

public interface IExpedition {
    void ajouterTroncon(ElementTroncon troncon);
    void expedier();
    void confirmerLivraison();
    double estimerCout();
    String getNomEtat();
}
