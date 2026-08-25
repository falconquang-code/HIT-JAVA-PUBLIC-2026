public class Car extends Vehicel{

    public boolean luxury;

    public boolean isLuxury() {
        return luxury;
    }

    public void setLuxury(boolean luxury) {
        this.luxury = luxury;
    }
    @Override
    public double getDiscountPrice() {
        return 0;
    }
    void LogLuxury(){
        if (luxury){
            System.out.print("nha san xuat la: "+getManufacturer().getName());
        }
    }
}
