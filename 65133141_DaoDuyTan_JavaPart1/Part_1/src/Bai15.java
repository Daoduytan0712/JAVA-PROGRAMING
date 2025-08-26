import java.util.Scanner;

public class Bai15 {
    public static String convertDecimalToBinary(int value) {
        if (value == 0) return "0"; // Trường hợp cơ bản
        if (value == 1) return "1"; // Trường hợp cơ bản
        return convertDecimalToBinary(value / 2) + (value % 2);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap so thap phan can chuyen sang he nhi phan: ");
        int n = sc.nextInt();
        System.out.print("Chuyen so tu thap phan sang nhi phan: ");
        System.out.println(n + " -> " + convertDecimalToBinary(n));
    }
}