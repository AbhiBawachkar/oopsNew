package Basic;

public class Car {
    String Engine;
    String Color;
    int seat;
    int speed;
    int model;
    int price;

    public void accelerate(int increment) {
        speed += increment;
    }
    public void brake(int decrement) {
        speed -= decrement;
    }
}
