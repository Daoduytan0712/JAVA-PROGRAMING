import java.util.Scanner;

public class Bai38 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("NHap cac so nguyen (cac so cach nhau khoang trang):");
        String input = scanner.nextLine();

        String[] numbers = input.split("\\s+"); // Tach choi thanh so
        int sum = 0;

        for (String number : numbers) {
            sum += Integer.parseInt(number);
        }

        System.out.println("Tổng cac so la: " + sum);
    }
}
