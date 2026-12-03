package org.ghizlane.observer;

public interface Observable {
    void subscrie(Observer observer);
    void unsubscribe(Observer observer);
    void notifyObservers();
}
