import java.util.*;

public class Bai24 {
    private static final Random random = new Random();
    // Sinh ky tu ngau nhien t=
    public static char getRandomCharacter(char ch1, char ch2) {
        return (char) (ch1 + random.nextInt(ch2 - ch1 + 1));
    }

    // Sinh ky tu chu thuong
    public static char getRandomLowerCaseLetter() {
        return getRandomCharacter('a', 'z');
    }

    // Sinh ky tu chu hoa
    public static char getRandomUpperCaseLetter() {
        return getRandomCharacter('A', 'Z');
    }

    // inh ky tu so
    public static char getRandomDigitCharacter() {
        return getRandomCharacter('0', '9');
    }

    // Sinh ky tu bat ky (chu joa, thuong, so)
    public static char getRandomCharacter() {
        int type = random.nextInt(3);
        return switch (type) {
            case 0 -> getRandomLowerCaseLetter();
            case 1 -> getRandomUpperCaseLetter();
            default -> getRandomDigitCharacter();
        };
    }

    public static void main(String[] args) {
        System.out.println("175 ky tu ngau nhien:");
        for (int i = 1; i <= 175 ; i++) {
            System.out.print(getRandomCharacter() + " ");
            if (i % 25 == 0) {
                System.out.println(); // xuong dong moi 25 ky tu
            }
        }
    }
}
