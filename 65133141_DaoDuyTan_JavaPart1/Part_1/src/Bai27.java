import java.util.Scanner;

public class Bai27 {
    // Chuyen doi he nhi phan sang thap phan
    public static int parseBinary(String binaryString) {
        int decimal = 0;
        for (char bit : binaryString.toCharArray()) {

            if (bit != '0' && bit != '1') {
                throw new IllegalArgumentException("ERROR!");
            }
            decimal = decimal * 2 + (bit - '0');
        }
        return decimal;
    }

    public static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);

        System.out.print("Nhap chuoi nhi phan: ");
        String binary = sc.nextLine();
        System.out.println(binary + "-> " + parseBinary(binary));
    }
}
