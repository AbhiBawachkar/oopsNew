package Inheritance;

public class Child extends Father{

    public void Child(){
        System.out.println("Called Father Constructor");
    }
    @Override
    public void speaks(){
        System.out.println("English, Hindi, Marathi");
    }
    //Method Overriding, overriden the speak method of father by speaks method of child
}
