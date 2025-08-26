import java.util.Scanner;

public class Bai23 {
    public static int reverse(int n) {
        int daoNguoc = 0;
       n = Math.abs(n); // chuyen sang so duong

        while (n> 0) {
            int digit = n % 10; // chu so cuoi cung
            daoNguoc = daoNguoc * 10 + digit; // gan vao daonguoc
           n /= 10; // loai bo chu so cuoi cung
        }

        return daoNguoc;
    }

    public static void main(String[] args) {
        System.out.print("Nhap so can dao nguoc: ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println("So dao nguoc cua "+ n + " la: " + reverse(n));
    }
}
