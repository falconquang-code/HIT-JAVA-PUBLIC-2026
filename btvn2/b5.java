package btvn2;
import java.util.Scanner;

public class b5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap ttin nhan vien: ");
        String ttin = sc.nextLine();
        String [] newtt=ttin.trim().split("-");
        if (newtt.length<4){
            System.out.println("Thông tin nhập vào không đúng định dạng!");
            return;
        }
        String ma = newtt[0].trim();
        String tenNv = newtt[1].trim();
        String namSinh = newtt[2].trim();
        String viTri = newtt[3].trim();
        String formattedName = capitalizeName(tenNv);
        if(viTri.toLowerCase().contains("kỹ thuật") || viTri.toLowerCase().contains("ky thuat")){
            System.out.println("Phân loại: Nhân viên kĩ thuật");
        }
        else{
            System.out.println("Phân loại: Nhân viên nghiệp vụ");
        }
        int tuoi = Integer.parseInt(namSinh);
        int age = 2026 - tuoi;
        System.out.println("Mã nhân viên: " + ma + " | Họ và tên: " + formattedName + " | Tuổi: " + age + " | Bộ phận: " + viTri);
    }
    public static String capitalizeName(String name){
        String[] words = name.split("\\s+");
        String results = "";
        for(int i=0;i<words.length;i++){
            String word = words[i];
            if(word.length()>0){
                String firstChar = word.substring(0,1).toUpperCase();
                String remaining = word.substring(1).toLowerCase();
                results += firstChar + remaining;
                if(i<words.length -1){
                    results += " ";
                }
            }
        }
        return results.trim();
    }
}