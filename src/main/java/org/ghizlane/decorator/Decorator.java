package org.ghizlane.decorator;

public abstract class Decorator implements Component {

    protected Component component;

    public Decorator(Component component) {
        this.component = component;
    }

    @Override
    public String getDescription() {
        return component.getDescription();
    }

    @Override
    public double getCost() {
        return component.getCost();
    }
}