package btvn2;
import java.util.Scanner;
public class b2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập cạnh a: ");
        int a = Integer.parseInt(sc.nextLine());
        System.out.print("Nhập cạnh b: ");
        int b = Integer.parseInt(sc.nextLine());
        System.out.print("Nhập cạnh c: ");
        int c = Integer.parseInt(sc.nextLine());
        if (a + b > c && a + c > b && b + c > a) {
            if (a == b && b == c) {
                System.out.println("tam giac deu");
            } else if (a == b || b == c || c == a) {
                System.out.println("tam giac can");
            } else {
                System.out.println("tam giac thuong");
            }
            int chuVi = a + b + c;
            double p = chuVi / 2.0;
            double dienTich = Math.sqrt(p * (p - a) * (p - b) * (p - c));
            System.out.println("Chu vi: " + chuVi);
            System.out.println("Diện tích: " + dienTich);
        } else {
            System.out.println("du lieu khong hop le");
        }
    }
}
