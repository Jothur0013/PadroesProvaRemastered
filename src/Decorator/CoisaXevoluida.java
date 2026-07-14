package Decorator;

public class CoisaXevoluida extends Decorator{
    public CoisaXevoluida(Coisa coisa){
        super(coisa);
    }
    @Override
    public void coisaFazU(){
        super.coisaFazU();
        System.out.println("Coisa fazendo U de forma X só que uper duper!");
    }
}
