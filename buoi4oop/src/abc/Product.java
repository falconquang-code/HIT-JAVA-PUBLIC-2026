package abc;

public class Product {
    private int id;
    private String name;
    private double price;
    private int quantity;

    public Product(int quantity, String name, double price) {
        this.id = 978798;
        this.quantity = quantity;
        this.name = name;
        this.price = price;
    }

    public int getId(){
        return id;
    }

    public void setName(String fname) {
        name = fname;
        System.out.println(name);
    }

    public void printInfo(){
        System.out.println(id + " "+name+" "+price+" "+quantity);
    }
}
