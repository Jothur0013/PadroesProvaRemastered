package Wrapper;

public class ProjetorDiferenteWrapper implements Wrapper{
    private ProjetorDiferente projetor;
    public ProjetorDiferenteWrapper(ProjetorDiferente projetor) {
        this.projetor = projetor;
    }
    @Override
    public void wrapperFaz1(){
        projetor.wrapperFaz3();
    }
    @Override
    public void wrapperFaz2(){}
}
