package Observer;

import java.util.ArrayList;
import java.util.List;
public class MainChatinha {
    public static void main (String [] args){
        ClasseObservadora classeObservadora1 = new ClasseObservadora();
        ClasseObservadora2 classeObservadora2 = new ClasseObservadora2();
        List<Observer> BigEye = new ArrayList<>(); // suspeito, péssima conduta
        NegocioPadrao sujeito = new NegocioPadrao("Joaquim", 36, BigEye);
        BigEye.add(classeObservadora1);
        BigEye.add(classeObservadora2);
        sujeito.notifica(classeObservadora1);
        sujeito.notifica(classeObservadora2);
        sujeito.notificaTodos();
        sujeito.fazX(classeObservadora1);
        sujeito.fazY(classeObservadora2);
    }
}
