package model;
import java.util.Scanner;

public class Toy {
    Scanner sc=new Scanner(System.in);
    private String id;
    private String name;
    private double price;
    private int quantity;

    public Toy(String id, String name, double price, int quantity) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price<0){
            System.out.println("Gia ban khong hop le");
        }
        else{
            this.price = price;
        }
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        if (quantity<0){
            System.out.println("so luong khong hop le");
        }
        else{
            this.quantity=quantity;
        }
    }
    public double calculateDiscount(){
        return 0;
    }
    public void printInfo(){
        System.out.println("ma "+id);
        System.out.println("ten sp "+name);
        System.out.println("gia "+price);
        System.out.println("so luong "+quantity);
    }
}
