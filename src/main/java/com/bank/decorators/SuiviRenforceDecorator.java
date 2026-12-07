package com.bank.decorators;


public class SuiviRenforceDecorator extends OptionTronconDecorator {
    public SuiviRenforceDecorator(ElementTroncon tronconDecore) {
        super(tronconDecore);
    }


    @Override
    public double calculerCout(double poidsKg) {
        return tronconDecore.getDistanceKm() + 3.0;
    }
}
