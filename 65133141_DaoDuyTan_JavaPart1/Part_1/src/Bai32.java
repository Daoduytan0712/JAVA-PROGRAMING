import java.util.Scanner;
public class Bai32 {
    // Chuyen doi milisecond thanh hour, minutes, second
    public static String convertMillis(long timeMillis) {
        long seconds = (timeMillis / 1000) % 60;
        long minutes = (timeMillis / (1000 * 60)) % 60;
        long hours = (timeMillis / (1000 * 60 * 60));

        return String.format("%02d:%02d:%02d", hours, minutes, seconds);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap miliseconds: ");
        long millis = sc.nextLong();
        System.out.println( convertMillis(millis));
    }
}
