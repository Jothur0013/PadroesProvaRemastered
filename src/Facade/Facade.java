package Facade;

public class Facade {
    private Obj1 obj1;
    private Obj2 obj2;
    Facade(Obj1 obj1, Obj2 obj2){
        this.obj1=obj1;
        this.obj2=obj2;
    }
    public void objetosFazemJuntos(){
        obj2.fazisso();
        obj1.fazIssoDiferente();
    }

}
