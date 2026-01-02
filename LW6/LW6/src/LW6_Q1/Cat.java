package LW6_Q1;

public class Cat extends Pet {
    private String coatColor;

    // Accessors and Mutators [cite: 29]
    public String getCoatColor() { return coatColor; }
    public void setCoatColor(String coatColor) { this.coatColor = coatColor; }

    @Override
    public String speak() {
        return "Meow!";
    }
}