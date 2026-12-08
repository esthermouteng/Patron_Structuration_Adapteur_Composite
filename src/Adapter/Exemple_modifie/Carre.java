package Adapter.Exemple_modifie;

public class Carre implements Icarre{
     public float coté;

     public  Carre(float coté){
        super();
        this.coté = coté;

     }
     public float Aire(){
        return coté *coté;
     }
     public float Perimetre(){
        return coté * 4;

     }
    }


