public class Bai45 {
    public static double dequy(int i) {
        if (i == 1) {
            return 1.0 / 2;
        } else {
            return (double) i / (i + 1) + dequy(i - 1);
        }
    }

    public static void main(String[] args) {
        for (int i = 1; i <= 10; i++) {
            System.out.printf("dequy(%d) = %.3f\t", i, dequy(i));
        }
    }
}
