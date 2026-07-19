package btvn2;
import java.util.Scanner;
public class b3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập mật khẩu: ");
        String password = scanner.nextLine();
        String newPass = password.trim();
        int doDai = newPass.length();
        boolean coSo = false;
        boolean coHoa = false;
        for (int i = 0; i < doDai; i++) {
            char c = newPass.charAt(i);
            if (c >= '0' && c <= '9') {
                coSo = true;
            }
            if (c >= 'A' && c <= 'Z') {
                coHoa = true;
            }
        }
        if (doDai >= 8 && coSo == true && coHoa == true) {
            System.out.print("mat khau hop le: " + newPass);
        } else {
            System.out.println("mat khau ko hop le: ");
        }
        if (doDai < 8) {
            System.out.println("- Mật khẩu phải có độ dài tối thiểu là 8 ký tự.");
        }
        if (!coSo) {
            System.out.println("- Mật khẩu phải chứa ít nhất 1 chữ số.");
        }
        if (!coHoa) {
            System.out.println("- Mật khẩu phải chứa ít nhất 1 chữ cái viết hoa.");
        }
    }
}
