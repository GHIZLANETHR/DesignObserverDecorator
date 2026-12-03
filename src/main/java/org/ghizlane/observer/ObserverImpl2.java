package org.ghizlane.observer;

import java.util.ArrayList;
import java.util.List;

public class ObserverImpl2 implements Observer {
    private List<Integer> history= new ArrayList<>();
    @Override
    public void update(Observable o) {
        history.add(o.hashCode());
        double sum=0;
        for(int i = 0; i<history.size();i++) {
            sum+=history.get(i);
        }
        System.out.println("======== Observable Impl 2 ========");
        System.out.println("Moyenne = "+sum/history.size());
        System.out.println("======== Observable Impl 2 ========");
    }

    @Override
    public void update(int newState) {

    }
}
