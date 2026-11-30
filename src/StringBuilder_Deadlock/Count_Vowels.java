package StringBuilder_Deadlock;


import java.util.Scanner;

public class Count_Vowels {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String str = in.nextLine();

        int vowels = 0;
        int consonants = 0;
        int spaces = 0;
        str = str.toLowerCase();
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch >= 'a' && ch <= 'z') {
                if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                    vowels++;
                } else {
                    consonants++;
                }

            } else if (ch == ' ') {
                spaces++;
            }
        }
        System.out.println("Vowels: " + vowels);
        System.out.println("Consonants: " + consonants);
        System.out.println("Spaces: " + spaces);

    }
}
