package LW6_Q2;


import LW6_Q1.Cat;
import LW6_Q1.Dog;
import LW6_Q1.Pet;

import java.util.ArrayList;
import java.util.Scanner;

public class Q2_Q3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Pet> pets = new ArrayList<>();

        while (true) {
            System.out.print("Enter pet name (or 'STOP' to end): ");
            String name = sc.nextLine();
            if (name.equalsIgnoreCase("STOP")) break;

            System.out.print("Enter type ('c' for cat, 'd' for dog): ");
            char type = sc.nextLine().toLowerCase().charAt(0);

            Pet p = (type == 'c') ? new Cat() : new Dog();
            p.setName(name);
            pets.add(p);
        }

        // Q3: Grouped Output [cite: 26]
        System.out.println("\n--- Cats ---");
        for (Pet p : pets) {
            if (p instanceof Cat) System.out.println(p.getName());
        }

        System.out.println("\n--- Dogs ---");
        for (Pet p : pets) {
            if (p instanceof Dog) System.out.println(p.getName());
        }
    }
}