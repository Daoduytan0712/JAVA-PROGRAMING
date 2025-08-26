import java.util.Scanner;

public class Bai19 {
    // tinh tong cac chu so
    public static int sumDigits(int n) {
        int sum = 0;
        while (n != 0) {
            sum += n % 10; //lay chu so cuoi cung cong vao tong
            n /= 10; // Bo chu so cuoi
        }
        return sum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap so can tinh tong: ");
        int n = sc.nextInt();
        System.out.println("Tong chu so la: " + sumDigits(n));
    }
}
