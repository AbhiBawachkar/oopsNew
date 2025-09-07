package Encapsulation;

public class Human {
    private String gender;
    private String color;
    private int weight;
    private int height;

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public int getWeight() {
        return weight;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public void eat(int food){
        weight = weight + food;
    }
    public void workout(int days){
        weight = (int) (weight - (days * 0.5));
        height = (int) (height + (days * 0.5));
    }
}
