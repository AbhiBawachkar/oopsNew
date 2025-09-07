package Methods;

public class MethodExample {
    public static int arraySum(int[] nums){
        int res = 0;
        for(int i:nums){
            res = res + i;
        }
        return res;
    }

    public static String trimSpaces(String text){
        //text = text.trim().toUpperCase();
        return text.trim().toUpperCase();
    }

    public String isLower(String text){
        return text.toLowerCase();
    }

    //Example of variable args
    public static int addition(int...a){
        int res = 0;
        for(int i : a){
            res += i;
        }
        return res;
    }

    public static void main(String[] args) {
        int[] a = {1,2};
        System.out.println(arraySum(a));
        System.out.println(trimSpaces(" GGwP     "));

        MethodExample demo = new MethodExample();
        String ans = demo.isLower("ABHISHEK");
        System.out.println(ans);
        System.out.println(demo.trimSpaces("Abhishek     "));

        //no need of method overloading,just use one method and do the work.
        System.out.println(addition(1,2,3,45,5,6,7));
        System.out.println(addition(11,22,33,45,55,66,77));

        /* Calling static method using ClassName, no need to create an object.
        MethodExample.trimSpaces();
        MethodExample.arraySum();
        */

    }

}
