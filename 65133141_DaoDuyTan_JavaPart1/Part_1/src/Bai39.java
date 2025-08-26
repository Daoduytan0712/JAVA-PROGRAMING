import java.util.Scanner;

public class Bai39 {
    public static int hexToDecimal(String hex) {
        int decimal = 0;
        hex = hex.toUpperCase(); // chuyen ve uppercase

        for (int i = 0; i < hex.length(); i++) {
            char hexChar = hex.charAt(i);
            int digit = (hexChar >= '0' && hexChar <= '9') ? hexChar - '0' :
                    (hexChar >= 'A' && hexChar <= 'F') ? hexChar - 'A' + 10 : -1;

            if (digit == -1) throw new IllegalArgumentException("ERROR!");

            decimal = decimal * 16 + digit;
        }
        return decimal;
    }

    public static String decimalToHex(int decimal) {
        if (decimal == 0) return "0";

        StringBuilder hex = new StringBuilder();
        while (decimal > 0) {
            int remainder = decimal % 16;
            hex.insert(0, (remainder < 10) ? (char) ('0' + remainder) : (char) ('A' + remainder - 10));
            decimal /= 16;
        }
        return hex.toString();
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Hex → Decimal
        System.out.print("Nhap ma HEX can chuyen sang ma DEC: ");
        String str = sc.nextLine();
        System.out.println( str +" -> " + hexToDecimal(str));
        //  Decimal → Hex
        System.out.print("Nhap ma DEC can chuyen sang ma HEX: ");
        int DEC = sc.nextInt();
        System.out.println( DEC +"-> " + decimalToHex(DEC));
    }
}
