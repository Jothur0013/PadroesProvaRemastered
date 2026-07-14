package Observer;

public interface Sujeito {
    public void notifica(Observer o);
    public void fazX(Observer o);
    public void fazY(Observer o);
    public void notificaTodos();

    }
