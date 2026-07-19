package btvn2;
import java.util.Scanner;

public class b1 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Nhập x1: ");
        int x1 = Integer.parseInt(sc.nextLine());

        System.out.print("Nhập y1: ");
        int y1 = Integer.parseInt(sc.nextLine());

        System.out.print("Nhập x2: ");
        int x2 = Integer.parseInt(sc.nextLine());

        System.out.print("Nhập y2: ");
        int y2 = Integer.parseInt(sc.nextLine());
        double kc=Math.sqrt(Math.pow(x1-x2,2)+Math.pow(y1-y2,2));
        System.out.print("Khoảng cách giữa hai điểm A và B là: "+ kc);
    }
}
