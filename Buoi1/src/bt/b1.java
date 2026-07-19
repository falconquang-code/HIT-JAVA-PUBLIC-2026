package bt;

import java.util.Scanner;
public class b1 {
public static void tinhhcn(int a, int b) {
    System.out.println("chu vi hinh chu nhat la "+ (a*b)/2);
    System.out.println("dien tich hinh chu nhat la "+a*b);
}

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        tinhhcn(a, b);
    }
}
