package org.ghizlane.decorator;

public class ConcreteComponent implements Component {

    @Override
    public String getDescription() {
        return "Cafe simple";
    }

    @Override
    public double getCost() {
        return 10.0;
    }
}