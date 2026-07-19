package bt;

import java.util.Scanner;

public class b4 {
    public static void ktra(int n) {
        int sodoixung = 0;
        while (n != 0) {
            int socuoi = n % 10;
            sodoixung = sodoixung * 10 + socuoi;
            n = n / 10;
        }
        System.out.println(sodoixung);

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap vao mot so nguyen: ");
        int n = sc.nextInt();
       ktra(n);
    }
}
