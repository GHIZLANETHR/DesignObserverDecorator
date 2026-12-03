package org.ghizlane.decorator;

public class MilkDecorator extends Decorator {

    public MilkDecorator(Component component) {
        super(component);
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " + Lait";
    }

    @Override
    public double getCost() {
        return super.getCost() + 3.0;
    }
}