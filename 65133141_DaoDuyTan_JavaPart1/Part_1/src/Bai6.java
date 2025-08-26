import java.util.Scanner;

public class Bai6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();
        int num3 = sc.nextInt();
        if(num1 > num2){
            int temp = num1;
            num1 = num2;
            num2 = temp;
        }

        if(num2 > num3){
            int tmp = num2;
            num2= num3;
            num3 = tmp;
        }
        if(num1 > num2){
            int temp = num1;
            num1 = num2;
            num2 = temp;
        }

        System.out.println(num1 + "<=" + num2 + "<=" + num3);
    }
}
