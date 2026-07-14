package Decorator;

public class CoisaTipoX extends Decorator{
    public CoisaTipoX(Coisa coisa){
        super(coisa);
    }
    @Override
    public void coisaFazU(){
        super.coisaFazU();
        System.out.println("Coisa fazendo U de forma X!");
    }
}
