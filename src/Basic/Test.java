package Basic;

public class Test {
    public static void main(String[] args) {
        Car bmw = new Car();
        bmw.Color = "Black";
        bmw.Engine = "V8";
        bmw.model = 2019;
        bmw.speed = 50;
        System.out.println("base speed " + bmw.speed);
        bmw.accelerate(300);
        System.out.println("max speed " + bmw.speed);
    }

}
