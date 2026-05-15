package partie4;

import java.util.HashMap;

public class MainHashMap {

    public static void main(String[] args) {

        HashMap<String, Double> notes = new HashMap<>();

        
        notes.put("Ali", 15.5);
        notes.put("Sara", 18.0);
        notes.put("Amine", 13.5);

    
        System.out.println("Les notes :");
        for (String nom : notes.keySet()) {
            System.out.println(nom + " : " + notes.get(nom));
        }

       
        System.out.println("\nNote de Sara :");
        System.out.println(notes.get("Sara"));

        notes.put("Ali", 16.5);

      
        notes.remove("Amine");

        double somme = 0;

        for (double note : notes.values()) {
            somme += note;
        }

        double moyenne = somme / notes.size();

        System.out.println("\nMoyenne générale : " + moyenne);
    }
}