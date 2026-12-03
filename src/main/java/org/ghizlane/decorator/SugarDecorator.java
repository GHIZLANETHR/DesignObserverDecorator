package org.ghizlane.decorator;

public class SugarDecorator extends Decorator {

    public SugarDecorator(Component component) {
        super(component);
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " + Sucre";
    }

    @Override
    public double getCost() {
        return super.getCost() + 1.0;
    }
}