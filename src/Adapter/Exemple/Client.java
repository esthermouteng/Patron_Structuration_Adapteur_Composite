package Adapter.Exemple;

public class Client {
    public static void main(String[] args) {
        Carre carre = new Carre(10);
        System.out.println(carre.Aire());
        System.out.println(carre.Perimetre());


        AdaptRectangle adRectangle = new AdaptRectangle(new Rectangle(12, 2));
        System.out.println("l'aire du rectangle est"+adRectangle.Aire());
        System.out.println("le périmètre du rectangle est"+adRectangle.Perimetre());
        
    }

}
