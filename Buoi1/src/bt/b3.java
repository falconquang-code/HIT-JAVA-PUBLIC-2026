package bt;
import java.util.Scanner;
public class b3 {
    public static void tinh(int n){
        int gt=1;
        int tongchan=0;
        for (int i=1;i<=n;i++){
            gt*=i;
        }
        System.out.println("giai thua la: "+ gt);
        for (int i=1;i<n;i++){
            if (i%2==0){
                tongchan+=i;
            }
        }
        System.out.println("tong chan la: "+ tongchan);
    }
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        tinh(n);
    }
}
