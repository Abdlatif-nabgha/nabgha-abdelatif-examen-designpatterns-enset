package com.bank.decorators;


public class ManutentionSpecialeDecorator extends OptionTronconDecorator{
    public ManutentionSpecialeDecorator(ElementTroncon tronconDecore) {
        super(tronconDecore);
    }

    @Override
    public double calculerCout(double poidsKg) {
        return super.calculerCout(poidsKg) + 7.0;
    }
}
