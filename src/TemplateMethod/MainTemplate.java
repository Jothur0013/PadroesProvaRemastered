package TemplateMethod;

import java.util.ArrayList;
import java.util.List;

public class MainTemplate {
    public static void main (String[]args){
        ExtendoTemplate fazendoCoisas = new ExtendoTemplate("Seu Jorge");
        List<TemplateMethod> listadeTemplates = new ArrayList<>();
        listadeTemplates.add(fazendoCoisas);
        for (TemplateMethod template: listadeTemplates){
            template.esqueletoAlgoritmo();
        }
    }
}
