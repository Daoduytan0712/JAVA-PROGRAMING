import java.util.Scanner;
import java.util.Stack;

public class Bai21 {
    // Phan tich thua so nguyen to va in theo thu tu giam dan
    public static void printPrime_DaoNguoc(int n) {
        Stack<Integer> stack = new Stack<>();
        int factor = 2;

        while (n > 1) {
            while (n % factor == 0) {
                stack.push(factor); // luu vaoStack
                n /= factor;
            }
            factor++;
        }

        // In ra tu stack dao nguoc thu tu
        while (!stack.isEmpty()) {
            System.out.print(stack.pop() + " ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhập số nguyên dương: ");
        int n = scanner.nextInt();

        System.out.print("Cac thua so nguyen to " + n + " theo thu tu giam dan: ");
        printPrime_DaoNguoc(n);
    }
}