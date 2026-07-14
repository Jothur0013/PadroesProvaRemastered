package Facade;

public class SupostaMain {
    public static void main(String[] args) {
        Obj2 obj2 = new Obj2("Fulano");
        Obj1 obj1 = new Obj1("Ciclano");
        Facade esconde = new Facade(obj1,obj2);
        esconde.objetosFazemJuntos();
    }
}
