package Visitor;

public class CoisaB implements Coisa{
    @Override
    public void accept(Visitor v){
        v.visit(this);
    }
}
