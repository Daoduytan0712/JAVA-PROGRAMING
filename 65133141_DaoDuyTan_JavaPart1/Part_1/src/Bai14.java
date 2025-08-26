public class Bai14 {
    public static void main(String[] args) {
        int n = 6;
        //Pattern 1
        System.out.println("Pattern I");
        for(int i = 1; i<= n; i++) {
            for (int j = 1; j <= i; j++)
                System.out.print(j + " ");
            System.out.println();
        }
            //Pattern 2
        System.out.println("\nPattern II");
        for(int i = n; i >= 1 ; i--){
            for (int j = 1; j <= i ; j++)
                System.out.print(j + " ");
            System.out.println();
            }
            //Pattern 3
        System.out.println("\nPattern III");
        for (int i = 1; i <= n; i++) {
            for (int k = n - i; k > 0; k--) {
                System.out.print("  ");
            }
            for (int j = i; j >= 1; j--) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
        //Pattern 4
        System.out.println("\nPattern IV");
        for (int i = n; i >= 1; i--) {
            for (int k = n; k > i; k--) {
                System.out.print("  ");
            }
            for (int j = 1; j <= i; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }

    }
}
