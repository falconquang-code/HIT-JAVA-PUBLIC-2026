public class Bicycle extends Vehicel{
    @Override
    public double getDiscountPrice() {
        return getDiscountPrice()*0.15;
    }
}
