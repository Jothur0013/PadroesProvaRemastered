package Visitor;

public class PrintVisitor implements Visitor{
    @Override
    public void visit(CoisaA coisa){
        System.out.println("Amo amor");
    }
    @Override
    public void visit(CoisaB coisa){
        System.out.println("Minto, amo o amor que sinto por amar alguém rs.");
    }
}
