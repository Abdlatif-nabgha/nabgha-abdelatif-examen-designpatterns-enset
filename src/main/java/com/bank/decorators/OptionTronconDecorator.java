package com.bank.decorators;


import com.bank.model.Site;

public class OptionTronconDecorator implements ElementTroncon {
    protected final ElementTroncon tronconDecore;

    public OptionTronconDecorator(ElementTroncon tronconDecore) {
        this.tronconDecore = tronconDecore;
    }


    @Override
    public double calculerCout(double poidsKg) {
        return tronconDecore.calculerCout(poidsKg);
    }

    @Override
    public Site getDepart() {
        return tronconDecore.getDepart();
    }

    @Override
    public Site getArrivee() {
        return tronconDecore.getArrivee();
    }

    @Override
    public double getDistanceKm() {
        return tronconDecore.getDistanceKm();
    }
}
