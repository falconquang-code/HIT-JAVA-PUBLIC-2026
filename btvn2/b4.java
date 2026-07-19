package btvn2;
import java.util.Scanner;
public class b4 {
    public static double timmax(double[] diem, int n) {
        double max = diem[0];
        for (int i = 1; i < n; i++) {
            if (max < diem[i]) {
                max = diem[i];
            }
        }
        return max;
    }
    public static double dtb(double[] diem, int n) {
        double tb=0;
        for (int i = 0; i < n; i++) {
            tb+=diem[i];
        }
        return tb/n;
    }
    public static int ktra(double[] diem, int n) {
        int dem=0;
        for (int i = 0; i < n; i++) {
            if (diem[i]<=5.0){
                dem++;
            }
        }
        return dem;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n= Integer.parseInt(sc.nextLine());
        double [] diem=new double[n];
        for (int i=0;i<n;i++){
            System.out.print("nhap diem cua hoc sinh thu "+(i+1)+": ");
            diem[i]=Double.parseDouble(sc.nextLine());
        }
        System.out.println("diem cao nhat la: "+timmax(diem,n));
        System.out.println("diem trung binh la: "+dtb(diem,n));
        System.out.println("Số học sinh có điểm dưới trung bình (< 5.0): "+ktra(diem,n));
    }
}
