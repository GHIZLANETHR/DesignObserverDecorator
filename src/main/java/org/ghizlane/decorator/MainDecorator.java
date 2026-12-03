package org.ghizlane.decorator;

public class MainDecorator {

    public static void main(String[] args) {

        // Café simple
        Component cafe = new ConcreteComponent();

        System.out.println(cafe.getDescription());
        System.out.println("Prix : " + cafe.getCost() + " DH");

        // Ajouter du lait
        cafe = new MilkDecorator(cafe);

        // Ajouter du sucre
        cafe = new SugarDecorator(cafe);

        System.out.println("\nApres decoration :");
        System.out.println(cafe.getDescription());
        System.out.println("Prix total : " + cafe.getCost() + " DH");
    }
}