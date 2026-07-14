package Decorator;

public class TalDaMain {
    public static void main (String[] args){
        Coisa coisada = new CoisaAustralopitecus();
        coisada.coisaFazU();
        coisada = new CoisaTipoX(coisada);
        coisada.coisaFazU();
        coisada = new CoisaXevoluida(coisada);
        coisada.coisaFazU();
        coisada = new CoisaTipoX(new CoisaXevoluida(new CoisaAustralopitecus()));

    }
}
