import java.util.Arrays;
import java.util.Scanner;

public class Bai35 {
    // sap xep chuoi alphabet
    public static String sort(String s) {
        char[] charArray = s.toCharArray(); //chuyen chuoi thanh mang
        Arrays.sort(charArray);//sap xep
        return new String(charArray); // Chuyen mang ve chuoi
    }

    // kiem tra Anagram
    public static boolean isAnagram(String s1, String s2) {
        if (s1.length() != s2.length()) return false; //do dai khac nhau -> khong phai
        return sort(s1).equals(sort(s2)); //So sanh 2 chuoi sau khi sx
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap chuoi can sap xep: ");
        String str = sc.nextLine();
        System.out.println("Chuoi sau khi sap xep theo thu alphabet: " + sort(str) );
        String[][] testCases = {
                {"silent", "listen"},
                {"garden", "ranged"},
                {"split", "lisp"},
                {"hello", "world"},
                {"java", "jvaa"}
        };
        for (String[] pair : testCases) {
            if(isAnagram(pair[0],pair[1]) == true){
                System.out.println(pair[0] + " va " + pair[1] + " la Anagram.");
            }
            else System.out.println(pair[0] + " va " + pair[1] + " khong phai la Anagram.");

        }
    }
}
