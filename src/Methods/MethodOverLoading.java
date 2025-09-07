package Methods;

public class MethodOverLoading {

    public static int add(int a, int b){
        return a+b;
    }

    public static int add(int a, int b, int c){
        return a+b+c;
    }

    public static double add(double a, double b){
        return a+b;
    }

    public static int multiply(int x){
        return x*10;
    }

    public static String uppercase(String name){
        return name.toUpperCase();
    }


    public static void main(String[] args) {
        int res1 = add(1,2);
        int res2 = add(1,2,3);
        System.out.println("res1: " + res1 + " res2: "+ res2);

        int x = 10;
        System.out.println(multiply(x));
        System.out.println(x);
/* in the above case we set the value of x = 10, and passed that x to the multiply method
in this case what happend when we pass tha value, the copy of that value is passed and
not the actual value, due to which the actual value is not modified,
In Java, primitive types like int are passed by value, so the method gets a copy of x.
Changes inside multiply don’t affect the original variable x.
*/
        String name = "Abhi";
        System.out.println(uppercase(name));
        System.out.println(name);
/*
What will happen:
The method uppercase(name) converts the string "Abhi" to uppercase and returns a new string "ABHI".
System.out.println(uppercase(name)); will print ABHI.
However, the original string name remains unchanged because Java strings are immutable.
So, System.out.println(name); will print Abhi.
Key point:
String methods like toUpperCase() return a new string and do not change the original string.
You have to assign the new string to a variable if you want to keep the uppercase version.*/
    }
}

/*
How method overloading works:
Change the number of parameters
Change the data types of parameters
Change the order of parameters
*/
