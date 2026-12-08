package Composite.Exemple_Cours;
import java.util.ArrayList;
import java.util.List;

public class Dossier extends Element{
     private List<Element> elements;

    public Dossier(String nom) {
        super(nom, "dossier");
        this.elements = new ArrayList<>();
        
    }
    public void ajouter(Element e){
        if (e != null){
            elements.add(e);
        }
    }
    public void supprimer(Element e){
        elements.remove(e);
    }
    @Override 
    public void decrire(){
        System.out.println("Nom:"+nom+ "type:" +type);
        for(Element e : elements){
            e.decrire();
        }
    }

   


}
