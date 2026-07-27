import abc.Product;
import abc.Rectangle;
import java.util.Scanner;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        Rectangle hcn1= new Rectangle(7,9);
        Product sp1= new Product(123,"Fquang",1);
        System.out.println(sp1.getId());
        sp1.printInfo();
        sp1.setName("Fquang");
    }
}