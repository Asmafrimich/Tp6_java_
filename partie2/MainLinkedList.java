package partie2;

import java.util.LinkedList;

public class MainLinkedList {

    public static void main(String[] args) {

        LinkedList<Client> file = new LinkedList<>();

        
        file.add(new Client(1, "Asma"));
        file.add(new Client(2, "Sara"));
        file.add(new Client(3, "Amine"));

    
        System.out.println("File des clients :");
        for (Client c : file) {
            System.out.println(c);
        }

       
        System.out.println("\nClient servi :");
        System.out.println(file.poll());

   
        file.addLast(new Client(4, "Fatima"));

     
        System.out.println("\nClient en tête :");
        System.out.println(file.peek());

        System.out.println("\nNouvelle file :");
        for (Client c : file) {
            System.out.println(c);
        }
    }
}