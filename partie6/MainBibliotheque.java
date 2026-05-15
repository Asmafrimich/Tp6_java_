package partie6;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class MainBibliotheque {

    public static void main(String[] args) {

        
        ArrayList<Livre> livres = new ArrayList<>();

        livres.add(new Livre("111", "Java", "Ahmed", 2020));
        livres.add(new Livre("222", "Python", "Sara", 2021));
        livres.add(new Livre("333", "Reseau", "Ali", 2019));

       
        HashSet<String> categories = new HashSet<>();

        categories.add("Programmation");
        categories.add("Base de données");
        categories.add("Réseau");

    
        HashMap<String, String> emprunts = new HashMap<>();

        emprunts.put("Youssef", "Java");
        emprunts.put("Lina", "Python");

     
        System.out.println("Recherche du livre Java :");

        for (Livre l : livres) {
            if (l.getTitre().equalsIgnoreCase("Java")) {
                System.out.println(l);
            }
        }


        livres.removeIf(l -> l.getTitre().equalsIgnoreCase("Reseau"));

      
        System.out.println("\nLivres disponibles :");

        for (Livre l : livres) {
            System.out.println(l);
        }

       
        System.out.println("\n--- Rapport Final ---");

        System.out.println("Nombre de livres : " + livres.size());

        System.out.println("Catégories : " + categories);

        System.out.println("Emprunts : " + emprunts);
    }
}
