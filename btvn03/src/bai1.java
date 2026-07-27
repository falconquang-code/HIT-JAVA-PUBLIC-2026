import java.util.Scanner;
public class bai1 {
    public static void main(String [] args){
        Scanner sc= new Scanner(System.in);
        double r=Double.parseDouble(sc.nextLine());
        double pi=3.14;
        System.out.printf("%.3f %.3f",pi*2*r,pi*r*r);
    }
}
