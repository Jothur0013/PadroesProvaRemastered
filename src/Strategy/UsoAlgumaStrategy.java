package Strategy;

public class UsoAlgumaStrategy {
    private Strategy strategy;
    public UsoAlgumaStrategy(Strategy strategy){
        this.strategy = strategy;
    }
    public void fazendo(){
        if (strategy == null){
            System.out.println("Fazendo nada");
        }
        else{
            strategy.formadeFazer();
        }

    }
}
