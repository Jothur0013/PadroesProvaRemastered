package Decorator;

public class Decorator implements Coisa{
    protected Coisa coisaDecorada;

    public Decorator(Coisa coisa){
        this.coisaDecorada = coisa;
    }
    @Override
    public void coisaFazU(){
       this.coisaDecorada.coisaFazU();
    }
}
