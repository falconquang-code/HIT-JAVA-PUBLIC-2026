import java.util.Scanner;
public class bai2 {
        public static void main(String [] args){
            Scanner sc= new Scanner(System.in);
            String a=sc.nextLine();
            boolean kTra=true;
            int dDai=a.length();
            for(int i=0;i<dDai/2;i++){
                if(a.charAt(i)!=a.charAt(dDai-i-1)) {
                    kTra = false;
                    break;
                }
            }
            if(kTra){
                System.out.print(a.toUpperCase());
                System.out.print(" chuỗi đối xứng");
            }
            else{
                System.out.print(a.toLowerCase());
                System.out.print(" chuỗi không đối xứng");
            }
    }
}
