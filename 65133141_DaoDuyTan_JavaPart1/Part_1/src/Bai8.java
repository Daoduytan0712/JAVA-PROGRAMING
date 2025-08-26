import java.util.Scanner;

public class Bai8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap vao cac so nguyen (Nhap 0 de dung lai): ");
        int soDuong = 0;
        int soAm = 0;
        int sum = 0;
        double average;
        int count= 0;
        while (true){
            int n = sc.nextInt();
            if(n == 0)
                break;
            System.out.print(n + "  ");
            if(n > 0)
                soDuong++;
            else soAm++;
            sum +=n;
            count++;
        }
        average = (count > 0)? (double)sum/count:0; //tinh trung ninh cong
        System.out.println("\nCo " + soDuong + " so nguyen duong.");
        System.out.println("Co " + soAm + " so nguyen am.");
        System.out.println("Tong = " + sum);
        System.out.printf("Trung binh cong = %.2f", average);
    }
}
