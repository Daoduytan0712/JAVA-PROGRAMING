import java.util.Arrays;
import java.util.Random;

public class Bai40 {

    // Tìm kiếm tuan tu
    public static int linearSearch(int[] list, int key) {
        for (int i = 0; i < list.length; i++) {
            if (list[i] == key) return i;
        }
        return -1;
    }

    // Tim kiem nhi phan
    public static int binarySearch(int[] list, int key) {
        int left = 0, right = list.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (list[mid] == key) return mid;
            else if (list[mid] < key) left = mid + 1;
            else right = mid - 1;
        }
        return -1;
    }

    public static void main(String[] args) {
        int n= 100000;
        Random rand = new Random();

        //Tao mang ngau nhien
        int[] list = rand.ints(n, 1, 1000000).toArray();
        int key = list[rand.nextInt(n)]; // Chon so ngau nhien

        System.out.println("Random: " + key);

        // Do time linear search
        long startTime = System.nanoTime();
        int indexLinear = linearSearch(list, key);
        long endTime = System.nanoTime();
        System.out.println("Linear Search: " + (endTime - startTime) / 1_000_000.0 + " ms, Vị trí: " + indexLinear);

        // SAp xep mang cho binary search
        Arrays.sort(list);

        // 4. Do time binary search
        startTime = System.nanoTime();
        int indexBinary = binarySearch(list, key);
        endTime = System.nanoTime();
        System.out.println("Binary Search: " + (endTime - startTime) / 1_000_000.0 + " ms, Vị trí: " + indexBinary);
    }
}
