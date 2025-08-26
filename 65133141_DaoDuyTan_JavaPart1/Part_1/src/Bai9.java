import java.util.Scanner;

public class Bai9 {
    public static void thuaSoNguyenTo(int n){
        for (int i = 2; i<= Math.sqrt(n) ; i++){
            while (( n % i == 0)){
                System.out.print(i +" ");
                n/=i;
            }
        }
        if(n > 1)
            System.out.print(n);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        do{
            System.out.print("Nhap mot so nguyen duong: ");
            n = sc.nextInt();
            thuaSoNguyenTo(n);
        }while(n<0);

    }
}
