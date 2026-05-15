package partie5;

import java.util.TreeMap;

public class MainTreeMap {

    public static void main(String[] args) {

        TreeMap<Integer, String> etudiants = new TreeMap<>();

        etudiants.put(101, "Ali");
        etudiants.put(105, "Sara");
        etudiants.put(99, "Amine");
        etudiants.put(120, "Lina");

       
        System.out.println("Liste triée :");
        System.out.println(etudiants);

        
        System.out.println("\nPremier étudiant :");
        System.out.println(etudiants.firstEntry());

        System.out.println("\nDernier étudiant :");
        System.out.println(etudiants.lastEntry());

       
        System.out.println("\nEtudiants > 100 :");
        System.out.println(etudiants.tailMap(101));
    }
}
