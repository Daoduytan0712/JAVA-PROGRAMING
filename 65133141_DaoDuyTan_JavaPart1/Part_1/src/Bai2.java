import java.util.Scanner;

public class Bai2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s1 = "DHNT"; //nam trong string pool
        String s2 = new String("DHNT"); //nam trong heap memory(bộ nhớ được cấp phát ộng)
        if(s1 == s2) //== để so sanh dia chi o nho, khong so sanh noi dung.
            System.out.println("true");
        else System.out.println("false");
    }
}
