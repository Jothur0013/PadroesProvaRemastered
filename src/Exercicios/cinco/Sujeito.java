package Exercicios.cinco;

import java.util.ArrayList;
import java.util.List;
public class Sujeito {
    List<Observer> observers = new ArrayList<Observer>();
    public void addObserver(Observer o){
        observers.add(o);
    }
    public void notifyObservers(){
        for (Observer o : observers){
            o.update(this);
        }
    }
}
