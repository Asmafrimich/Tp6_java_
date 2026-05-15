package tp6;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class MainArrayList {

    public static void main(String[] args) {

        ArrayList<Etudiant> liste = new ArrayList<>();

      
        liste.add(new Etudiant(1, "Asma", 14.5));
        liste.add(new Etudiant(2, "Sara", 17));
        liste.add(new Etudiant(3, "hiba", 12));
        liste.add(new Etudiant(4, "Amina", 15.5));
        liste.add(new Etudiant(5, "Nora", 18));

     
        System.out.println("Liste des étudiants :");
        for (Etudiant e : liste) {
            System.out.println(e);
        }

        
        System.out.println("\nRecherche de Sara :");
        for (Etudiant e : liste) {
            if (e.getNom().equalsIgnoreCase("Sara")) {
                System.out.println(e);
            }
        }


        int idSupp = 3;

        liste.removeIf(e -> e.getId() == idSupp);

        System.out.println("\nAprès suppression :");
        for (Etudiant e : liste) {
            System.out.println(e);
        }

       
        Collections.sort(liste, Comparator.comparingDouble(Etudiant::getMoyenne));

        System.out.println("\nTri par moyenne :");
        for (Etudiant e : liste) {
            System.out.println(e);
        }

        
        Etudiant meilleur = Collections.max(
                liste,
                Comparator.comparingDouble(Etudiant::getMoyenne)
        );

        System.out.println("\nMeilleur étudiant :");
        System.out.println(meilleur);
    }
}