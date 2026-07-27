package abc;

public class Rectangle {
    private double cdai;
    private double crong;
    public String kTra(){
        return cdai<= 0 && crong <=0 ? "am": "duong";
    }
    public Rectangle(double cdai, double crong) {
        this.cdai = cdai;
        this.crong = crong;
    }

    public void tTinh(){
        System.out.println("dien tich la: "+cdai*crong);
        System.out.println("chu vi la: "+(cdai+crong)/2);
    }
}
