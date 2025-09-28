package Polymorphism.CompileTime;

public class Demo {
    public void add(int a, int b){
        System.out.println(a+b);
    }

    public void add(int a, int b, int c){
        System.out.println(a+b+c);
    }

    public void multiply(int a, int b){
        System.out.println(a*b);
    }

    public void multiply(int a, int b, long c){
        System.out.println(a*b*c);
    }

    public static void main(String[] args) {
        Demo test = new Demo();
        test.add(4,5);
        test.add(4,5,6);
        test.multiply(4,5);
        test.multiply(5,1,8);
    }
}
