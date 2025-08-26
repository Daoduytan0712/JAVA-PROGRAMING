import java.util.Arrays;
import java.util.Scanner;

public class Bai12 {
    public static void daoNguoc(int[]a){
        int left = 0;
        int right = a.length -1;
        while (left < right){
            int temp = a[left];
            a[left] = a[right];
            a[right] = temp;
            left++;
            right--;
        }
    }
    public static int[] daoNguocCopy(int[]a){
        int lenght = a.length;
        int[]array = new int[lenght];
        for(int i = 0; i< lenght; i++){
            array[i] = a[lenght - 1 - i];
        }
        return array;
    }
    public static int[] nhapmang(int n){
        Scanner scanner = new Scanner(System.in);
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Nhap phan tu thu " + i + ": ");
            arr[i] = scanner.nextInt();
        }
        return arr;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap phan tu cua mang: ");
        int n = sc.nextInt();
        int[] a = nhapmang(n);
        System.out.println("Mang vua nhap: " + Arrays.toString(a));
        //Copy mang va dao nguoc
        int []array_copy =  daoNguocCopy(a);
        System.out.println("Mang sau khi copy va dao nguoc: " + Arrays.toString(array_copy));

        //mang dao nguoc truc tiep
        daoNguoc(a);
        System.out.println("Mang dao nguoc truc tiep: " + Arrays.toString(a));

    }
}

