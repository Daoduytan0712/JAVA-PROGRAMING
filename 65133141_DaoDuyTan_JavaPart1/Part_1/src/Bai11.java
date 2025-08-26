import java.util.Scanner;

public class Bai11 {
    public static boolean prime(int n ){
        if(n < 2) return false;
        for(int i = 2; i <= Math.sqrt(n); i++)
            if(n % i == 0)
                return false;
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int count = 0;
        int number = 0;
        while (count < 1000){
            if(prime(number)) {
                System.out.printf("%d  ", number);
                count++;
                if(count % 10 == 0)
                    System.out.println();
            }
            number++;
        }

    }
}
