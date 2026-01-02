
import LW6_Q1.Cat;
import LW6_Q1.Dog;
import LW6_Q1.Pet;

import java.util.ArrayList;
import java.util.Scanner;

public class Q6 {
    static ArrayList<Pet> allPets = new ArrayList<>();
    static ArrayList<Cat> catArray = new ArrayList<>();
    static ArrayList<Dog> dogArray = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {int choice = -1;
        while (choice != 0) {
            System.out.println("\n1. Add Cat\n2. Add Dog\n3. Remove Cat\n4. Remove Dog\n0. Quit");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1 -> addCat();
                case 2 -> addDog();
                case 3 -> removePet("cat");
                case 4 -> removePet("dog");
            }
        }
    }

    private static void addCat() {
        System.out.print("Name: "); String name = sc.nextLine();
        System.out.print("Color: "); String color = sc.nextLine();
        Cat c = new Cat(); c.setName(name); c.setCoatColor(color);
        allPets.add(c); catArray.add(c);
    }

    private static void addDog() {
        System.out.print("Name: "); String name = sc.nextLine();
        System.out.print("Weight: "); double weight = Double.parseDouble(sc.nextLine());
        Dog d = new Dog(); d.setName(name); d.setWeight(weight);
        allPets.add(d); dogArray.add(d);
    }

    private static void removePet(String type) {
        System.out.print("Enter name to remove: ");
        String name = sc.nextLine();
        allPets.removeIf(p -> p.getName().equals(name));
        if (type.equals("cat")) catArray.removeIf(c -> c.getName().equals(name));
        else dogArray.removeIf(d -> d.getName().equals(name));
    }
}