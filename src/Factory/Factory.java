package Factory;

public class Factory {
    public static PadraoObjetoFactory create(String ObjetoFactory) {
        if (ObjetoFactory.equalsIgnoreCase( "ObjetoFactory1")) {
            return new ObjetoFactory1();
        }
        else return null;
        }
}
