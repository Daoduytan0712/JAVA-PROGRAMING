import java.util.Scanner;

public class Bai20 {
    //Dem so lan xuat hien ki tu trong chuoi
    public static int count(String str, char a) {
        int count = 0;
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == a) {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap chuoi can kiem tra: ");
        String str = sc.nextLine();
        System.out.print("Nhap ki tu can kiem tra: ");
        char c = sc.nextLine().charAt(0);
        System.out.println("So lan xuat hien cua '" + c + "' la: " + count(str, c));

    }
}
