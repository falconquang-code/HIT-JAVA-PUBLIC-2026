import java.util.Scanner;
import java.util.Random;
public class bai3 {
    public static void main(String [] args){
        Scanner sc= new Scanner(System.in);
        Random rd=new Random();
        int a=rd.nextInt(101);
        int b = rd.nextInt(101);
        int c = rd.nextInt(201);
        System.out.print(a +"+"+b+"="+c);
        String d = sc.nextLine();
        boolean kTra=true;
        if((a+b==c && d.equalsIgnoreCase("phep tinh dung")) || a+b!=c && d.equalsIgnoreCase("phep tinh sai")){
            System.out.println("Ban da tra loi dung");
        }
        else {
            System.out.println("Ban da tra loi sai");
        }
    }
}