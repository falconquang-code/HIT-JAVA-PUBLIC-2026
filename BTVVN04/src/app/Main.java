package app;
import model.Toy;
import model.ElectronicToy;
import model.PlushToy;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
          Toy[] arr=new Toy[3];
          arr[0]= new Toy("297","Bo xep hinh",361,1);
          arr[1]= new ElectronicToy("105","Robot",560,1,3);
          arr[2]= new PlushToy("222","Gaubong",300,1,"bong gon");
          for (int i=0;i<3;i++){
              arr[i].printInfo();
              System.out.println(" ");
          }
        }
    }