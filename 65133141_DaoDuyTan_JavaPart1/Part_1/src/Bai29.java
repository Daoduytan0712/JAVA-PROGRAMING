import java.util.Arrays;
import java.util.Scanner;

public class Bai29 {
    //nhap mang so nguyen
    public static void nhapMangSoNguyen(int[] array, int n){
        Scanner sc = new Scanner(System.in);
        for(int i = 0; i< n; i++){
            System.out.print("Nhap phan tu thu " + i + " : ");
            array[i] = sc.nextInt();
        }
    }
    //nhap mang so thuc
    public static void nhapMangSoThuc(double[] array){
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < array.length; i++) {
            System.out.print("Nhap phan tu thu " + (i) + ": ");
            array[i] = sc.nextDouble();
        }
    }
    // Trung binh mang so nguyen
    public static int average(int[] array) {
        int sum = 0;
        for (int num : array) {
            sum += num;
        }
        return sum / array.length;
    }

    // Trung binh mang so thuc
    public static double average(double[] array) {
        double sum = 0;
        for (double num : array) {
            sum += num;
        }
        return sum / array.length;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //mang so nguyen
        System.out.print("Nhap so phan tu cua mang so nguyen: ");
        int n = sc.nextInt();
        int[]a = new int[n]; //khoi tao mang
        nhapMangSoNguyen(a,n);
        System.out.println("Mang so nguyen vua nhap: " + Arrays.toString(a));
       //nhap mang so thuc
        System.out.print("Nhap so phan tu cua mang so thuc: ");
        int m = sc.nextInt();
        double[] arr = new double[m];
        nhapMangSoThuc(arr);
        System.out.println("Mang so thuc vua nhap: " + Arrays.toString(arr));
        System.out.println("Trung binh mang so nguyen: " + average(a));
        System.out.printf("Trung binh mang so thuc: %.2f " , average(arr));
    }
}
