package Observer;

public class ClasseObservadora implements Observer{
    @Override
    public void update(){
        System.out.println("Fui notificado!");
    }
}
