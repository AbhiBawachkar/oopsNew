package Encapsulation;

public class Cars {
    private String name;
    private int price;
    //these are instance variable


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        if(price < 0){
            throw new IllegalArgumentException("Price cannot be negative");
            //System.out.println("Price cannot be negative");
        }
        else
            this.price = price;
    }
}
