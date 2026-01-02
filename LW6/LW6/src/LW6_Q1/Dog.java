package LW6_Q1;

public class Dog extends Pet {
    private double weight;

    // Accessors and Mutators [cite: 29]
    public double getWeight() { return weight; }
    public void setWeight(double weight) { this.weight = weight; }

    @Override
    public String speak() {
        return "Woof!";
    }
}