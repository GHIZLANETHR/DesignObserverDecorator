package org.ghizlane.observer;

public class ObserverImpl1 implements Observer {
    @Override
    public void update(Observable o) {
        if(o instanceof ObservableImpl) {
            System.out.println("********OBS Impl 1 **********");
            System.out.println("New State: " +((ObservableImpl)o).getState());
            System.out.println("********Observable Impl 1 **********");
        }


    }

    @Override
    public void update(int newState) {

    }
}
