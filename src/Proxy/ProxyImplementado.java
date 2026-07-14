package Proxy;
public class ProxyImplementado {
    private ElementoReal elemento;
    private String analiseElemento;

    public ProxyImplementado(String analiseElemento){
        this.analiseElemento = analiseElemento;
    }
    public void acessoElementoReal(){
        if (analiseElemento == null){
            System.out.println("Acesso Denied.");
        }
        if(this.elemento == null){
            this.elemento = new ElementoReal();
        }
        this.elemento.acesso();}

}
