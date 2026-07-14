package TemplateMethod;

public abstract class TemplateMethod {
    String coisa;
    public TemplateMethod(String coisa) {
        this.coisa = coisa;
    }
    public abstract void fazAlgoDif();
    public abstract void vcEscolheoqFaz();
    public void esqueletoAlgoritmo(){
        fazAlgoDif();
        vcEscolheoqFaz();
    }
}
