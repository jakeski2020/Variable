//had to look up how to use the public static methods.
import java.util.Scanner;
public class PartC {
    public static int countVowels(String phrase) {
        int count = 0;
        for (int i = 0; i < phrase.length(); i++) {
            if (isVowel(phrase.charAt(i))) {
                count++;
            }
        }
        return count;}
    public static boolean isVowel(char c) {
        return c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u'
            || c == 'A' || c == 'E' || c == 'I' || c == 'O' || c == 'U';
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter a phrase: ");
        String phrase = in.nextLine();
        int vowels = countVowels(phrase);
        System.out.println("Number of vowels: " + vowels);
        in.close();
    }
}

