package Visitor;

import java.util.List;
import java.util.ArrayList;
public class MainVisitadora {
    public static void main(String[] args){
        CoisaA coisas = new CoisaA();
        CoisaB coisinha = new CoisaB();
        List<Coisa> listaCoisas = new ArrayList<>();
        listaCoisas.add(coisas);
        listaCoisas.add(coisinha);

        PrintVisitor visitadorMensageiro = new PrintVisitor();

        for(Coisa coisa: listaCoisas){
            coisa.accept(visitadorMensageiro);

        }
    }
}
