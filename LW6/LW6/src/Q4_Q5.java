
import LW6_Q1.Cat;
import LW6_Q1.Dog;
import LW6_Q1.Pet;

import java.util.ArrayList;
import java.util.Scanner;

public class Q4_Q5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Pet> allPets = new ArrayList<>();
        ArrayList<Dog> dogArray = new ArrayList<>();

        while (true) {
            System.out.print("Name (STOP to quit): ");
            String name = sc.nextLine();
            if (name.equalsIgnoreCase("STOP")) break;

            System.out.print("Type ('c'/'d'): ");
            char type = sc.nextLine().toLowerCase().charAt(0);

            if (type == 'c') {
                Cat c = new Cat();
                c.setName(name);
                System.out.print("Coat Color: ");
                c.setCoatColor(sc.nextLine());
                allPets.add(c);
            } else {
                Dog d = new Dog();
                d.setName(name);
                System.out.print("Weight: ");
                d.setWeight(Double.parseDouble(sc.nextLine()));
                allPets.add(d);
                dogArray.add(d);
            }

            // Q5: Dog Weight Statistics
            if (!dogArray.isEmpty()) {
                double sum = 0, min = dogArray.get(0).getWeight(), max = dogArray.get(0).getWeight();
                for (Dog d : dogArray) {
                    double w = d.getWeight();
                    sum += w;
                    if (w < min) min = w;
                    if (w > max) max = w;
                }
                System.out.println("Avg Weight: " + (sum / dogArray.size()));
                System.out.println("Min Weight: " + min);
                System.out.println("Max Weight: " + max);
            }
        }
    }
}