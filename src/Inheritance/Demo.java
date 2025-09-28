package Inheritance;

public class Demo {
    public static void main(String[] args) {
        Child abhi = new Child();
        abhi.setAge(25);
        abhi.setName("Abhishek Bawachkar");
        abhi.setHouse(2);
        abhi.setCity("Mumbai");
        System.out.println(abhi.getAge());
        System.out.println(abhi.getName());
        System.out.println(abhi.getHouse());
        System.out.println(abhi.getCity());
        abhi.speaks();
        abhi.speaks();;
        Father bharat = new Father();
        bharat.speaks();


    }
}
