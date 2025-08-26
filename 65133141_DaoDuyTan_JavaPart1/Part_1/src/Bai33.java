import java.util.Scanner;

public class Bai33 {
    public static boolean isPalindrome(String str) {
        str = str.toLowerCase(); // Chuan hoa chuoi
        int left = 0, right = str.length() - 1;

        while (left < right) {
            if (str.charAt(left) != str.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap chuoi: ");
        String input = sc.nextLine();

        if (isPalindrome(input)) {
            System.out.println("Chuoi '" + input + "' la Palindrome.");
        } else {
            System.out.println("Chuoi '" + input + "' khong phai la Palindrome.");
        }
    }
}
