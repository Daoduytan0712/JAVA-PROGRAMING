import java.util.Scanner;

public class Bai47 {
    public static String replace(String x, String y, String z) {
        return x.replace(y, z);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Nhap x
        System.out.print("Nhập xau ban dau: ");
        String x = scanner.nextLine();

        // Nhap y can thay the
        System.out.print("Nhap xau can thay the: ");
        String y = scanner.nextLine();

        // Nhap z  de thay the
        System.out.print("Nhap xau thay the: ");
        String z = scanner.nextLine();

        String result = replace(x, y, z);
        System.out.println("Xau sau khi thay the: " + result);
    }
}
