import java.util.Scanner;

public class Bai48 {
    public static void reverseDisplay(int value) {
        if (value < 10) {
            System.out.print(value); //in ra so cuoi cung
        } else{
            System.out.print(value % 10);
            reverseDisplay(value / 10);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap so can dao nguoc: ");
        int n = sc.nextInt();
        System.out.print("Đảo ngược số " + n +" : ");
        reverseDisplay(n);
    }
}
