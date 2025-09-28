package Inheritance;

public class GrandParent {
    private String name;
    private int age;
    private int house;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getHouse() {
        return house;
    }

    public void setHouse(int house) {
        this.house = house;
    }

    public GrandParent(){
        System.out.println("Called GrandParent Constructor");
    }

    public void speaks(){
        System.out.println("marathi");
    }
}
