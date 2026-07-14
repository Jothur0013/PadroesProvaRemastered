package Visitor;

public class CoisaA implements Coisa {
    @Override
    public void accept(Visitor v){
        v.visit(this);
    }
}
