package org.ghizlane.observer;
public interface Observer {
    void update(Observable o);


    void update(int newState);
}
