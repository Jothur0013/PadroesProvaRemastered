package Observer;

import java.util.List;

public class NegocioPadrao implements Sujeito{
    String nome;
    int numero;
    List<Observer> Observers;
    NegocioPadrao(String nome, int numero, List<Observer> Observers){
        this.nome = nome;
        this.numero = numero;
        this.Observers = Observers;

    }
    @Override
    public void notifica(Observer o){
        o.update();
    }
    @Override
    public void fazX(Observer o){
        System.out.println("Fez x");
    }
    @Override
    public void fazY(Observer o){
        System.out.println("Fez y");
    }
    @Override
    public void notificaTodos(){
        for(Observer o : Observers){
            o.update();
        }
    }
}
