package Composite.Exemple_Cours;

public class Client {
 public static void main(String[] args) {
    Element f1 = new Fichier("name", "txt");
    Element f2 =new Fichier("rebecca", "pdf");

    Dossier racine =new Dossier("Racine");
    Dossier sousDossier = new Dossier("Tp");

    sousDossier.ajouter(f2);
    racine.ajouter(f1);
    racine.ajouter(sousDossier);

    System.out.println("Description d'un fichier:");
    f1.decrire();
    System.out.println("Description d'un dossier" );
    racine.decrire();
 }
}
