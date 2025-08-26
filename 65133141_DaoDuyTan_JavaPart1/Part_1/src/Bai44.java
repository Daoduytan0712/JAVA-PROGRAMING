import java.util.Scanner;

public class Bai44 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhap chuoi: ");
        String input = scanner.nextLine();

        // Dung StringBuilder de luu tru tam
        StringBuilder word = new StringBuilder();

        // Duyet tung ki tu trong chuoi
        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);

            // neu la chu cai them vao tu hien tai
            if (Character.isLetter(ch)) {
                word.append(ch);
            } else {
                if (word.length() > 0) {
                    System.out.println(word);
                    word.setLength(0);
                }
            }
        }

        if (word.length() > 0) {
            System.out.println(word);
        }


    }
}
