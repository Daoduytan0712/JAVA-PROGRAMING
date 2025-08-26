import java.util.Scanner;

public class Bai26 {
    public static int UCLN(int a, int b){
        while(b != 0){
            int du = a % b;
            a = b;
            b = du;
        }
        return a;
    }
    public static int BCNN(int a, int b){
        return a / UCLN(a, b) * b;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap hai so a, b: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.println("Uoc chung lon nhat cua " + a + " va "+ b +" la: " +UCLN(a,b));
        System.out.println("Boi chung nho nhat cua " + a + " va "+ b +" la: " +BCNN(a,b));


    }
}
