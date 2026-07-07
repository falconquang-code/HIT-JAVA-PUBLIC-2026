import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        System.out.println("nhap n: " + n);
        int f = scanner.nextInt();
        int[] mang = new int[f];
        for (int i = 0; i < f; i++) {
            System.out.print("nhap phan tu thu " + i + "=");
            mang[i] = scanner.nextInt();
        }
        for (int i = 0; i < f; i++) {
            System.out.print(mang[i] + " ");
        }
        System.out.println();
        int tong = 0;
        for (int i = 0; i < f; i++) {
            tong += mang[i];
        }
        System.out.println("tong cac phan tu la: " + tong);
        int hieu= mang[f-1] - mang[0];
        System.out.println("hieu 2 phan tu la: " + hieu);
        int max=mang[0];
        for (int i = 1; i < f; i++) {
            if (mang[i]>max){
                max=mang[i];
            }
        }
        System.out.println("phan tu lon nhat la: " + max);
        int min=mang[0];
        for (int i = 1; i < f; i++) {
            if (mang[i]<max){
                max=mang[i];
            }
        }
        System.out.println("phan tu nho nhat la: " + min);
    }
}