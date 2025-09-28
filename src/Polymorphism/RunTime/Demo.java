package Polymorphism.RunTime;

import Encapsulation.Human;

public class Demo {
    public class animal {
        public void speak(){
            System.out.println(".....");
        }

        public void eat(){
            System.out.println("....");
        }

        public void legs(){
            System.out.println("....");
        }

    }

    public class human extends animal{

        @Override //just to display that it is supposed to be ovveridden
        public void speak(){
            System.out.println("man mad language");
        }

        public void eat(){
            System.out.println("Plants and other animals");
        }

        public void legs(){
            System.out.println(2);
        }


    }

    public class domestic extends human{

        public void type(){
            System.out.println("pet");
        }
    }

    public static void main(String[] args) {
        Demo demo = new Demo();
        animal human = demo.new animal();
        domestic dog = demo.new domestic();
        dog.type();
        dog.legs();
    }
}
