package partie3;

import java.util.HashSet;
import java.util.TreeSet;

public class MainSet {

    public static void main(String[] args) {

        HashSet<String> matieres = new HashSet<>();

        
        matieres.add("Java");
        matieres.add("Math");
        matieres.add("dev web");
        matieres.add("Jee");

     
        System.out.println("HashSet :");
        for (String m : matieres) {
            System.out.println(m);
        }

      
        TreeSet<String> tree = new TreeSet<>(matieres);

        
        System.out.println("\nTreeSet trié :");
        for (String m : tree) {
            System.out.println(m);
        }
    }
}
