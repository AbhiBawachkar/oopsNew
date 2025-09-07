package Encapsulation;

public class Demo {
    public static void main(String[] args) {
        Cars audi = new Cars();
        audi.setName("audi-R8");
        System.out.println("Car Name: " + audi.getName());
        audi.setPrice(-1);
        System.out.println("Car Price: " + audi.getPrice());
    }
}
