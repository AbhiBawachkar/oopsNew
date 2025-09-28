package Inheritance;

public class Father extends GrandParent{
    private int money;
    private String city;

    public int getMoney() {
        return money;
    }

    public void setMoney(int money) {
        this.money = money;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    private void add(){

    }
    public Father(){
        System.out.println("Called Father Constructor");
    }

    public void speaks(){
        System.out.println("Marathi,Hindi");
    }

    public static void beat(){
        System.out.println("beating");
    }
    public void dance(){
        System.out.println("No");
    }

}
