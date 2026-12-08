package Composite.Exemple_Cours;

public class Fichier extends Element {

    public Fichier(String nom, String type){
        super(nom,type);
        if(!"txt".equalsIgnoreCase(type) && !"pdf".equalsIgnoreCase(type)){
           throw new IllegalArgumentException("type de fichiet invalide" +type);
        }
    }
    @Override 
    public void decrire(){
        System.out.println("Nom:"+nom+ "type:"+type);
        

    }

}
