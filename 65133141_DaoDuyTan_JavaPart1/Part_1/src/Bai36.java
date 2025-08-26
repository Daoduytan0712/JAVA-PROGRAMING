import java.util.Scanner;

public class Bai36 {
    // Tinh Fibonacci = recurrsion
    public static long fib1(long index) {
        if (index == 0) return 0;
        if (index == 1) return 1;
        return fib1(index - 1) + fib1(index - 2);
    }

    // Tính Fibonacci bang vonglap
    public static long fib2(long index) {
        if (index == 0) return 0;
        if (index == 1) return 1;

        long a = 0, b = 1;
        for (int i = 2; i <= index; i++) {
            long temp = b;
            b = a + b;
            a = temp;
        }
        return b;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap so fibonaci can tinh: ");
        int index = sc.nextInt();
        // De quy
        System.out.println("Fibonacci (De quy) cua " + index + " la: " + fib1(index));

        // Tinh bang vong lap
        System.out.println("Fibonacci (Vong lap) cua " + index + " la: " + fib2(index));
    }
}
