package org.ghizlane;

import org.ghizlane.observer.ObservableImpl;
import org.ghizlane.observer.Observer;
import org.ghizlane.observer.ObserverImpl1;
import org.ghizlane.observer.ObserverImpl2;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ObservableImpl observable = new ObservableImpl();
        Observer o1= new ObserverImpl1();
        Observer o2= new ObserverImpl2();
        observable.subscrie(o1);
        observable.subscrie(o2);
        observable.subscrie(new Observer(){

            @Override
            public void update(int newState) {
                System.out.println("======== Observable Impl 3 ========");
                System.out.println("Res= " + newState * Math.cos(newState));
                System.out.println("======== Observable Impl 3 ========");

            }
        });
        observable.setState(60);
        observable.setState(80);
        observable.unsubscribe(o2);
        observable.setState(90);

    }

}