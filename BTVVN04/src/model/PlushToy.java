package model;

public class PlushToy extends Toy{
    private String material;

    public PlushToy(String id, String name, double price, int quantity,String material) {
        super(id, name, price, quantity);
        this.material=material;
    }
    public void setMaterial(){
        this.material=material;
    }

    public String getMaterial() {
        return material;
    }
    @Override
    public double calculateDiscount(){
        return getPrice()*0.1;
    }
    @Override
    public void printInfo(){
        super.printInfo();
        System.out.println("vat lieu "+material);
        System.out.println("giam gia "+calculateDiscount());
    }
}
