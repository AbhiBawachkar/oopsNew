package Polymorphism.RunTime;

public class Demo2 {
    public static void main(String[] args) {
        animal man = new Humans(); //this is called as upcasting
        //I can only acccess to the methods which are present in animal
        //coz i am referening to the animal class and creating an object of human
        //so i wont be able tp access the methods of Humans class i.e brain class
        //man.brain(); this will give an error
        man.speak();
        man.legs();
    }
}
