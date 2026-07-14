package Observer;

public class ClasseObservadora2 implements Observer{
    @Override
    public void update(){
        System.out.println("Fui notificado tambem!");
    }
}
