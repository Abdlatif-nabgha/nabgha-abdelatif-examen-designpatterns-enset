package com.bank.observers;


public interface ExpeditionObserver {
    void actualiser(Expedition expedition, String ancienEtat, String nouvelEtat);
}
