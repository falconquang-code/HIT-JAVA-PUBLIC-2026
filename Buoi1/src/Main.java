import java.util.Scanner;
public class Main {
    public static void tinh(int a[]){
        for (int i=0;i<10;i++){
            a[i]=i;
            System.out.print(a[i]+" ");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int [] a= new int[10];
        tinh(a);
    }
}
