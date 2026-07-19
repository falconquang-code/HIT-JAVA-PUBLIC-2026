package bt;
import java.util.Scanner;
public class b2 {
    public static void ktra(int n){
        if (n%4==0){

            System.out.print("nam nhuan");
        }
        else{
            System.out.print("nam thuong");
        }
    }
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        int n= sc.nextInt();
        ktra(n);
    }
}
