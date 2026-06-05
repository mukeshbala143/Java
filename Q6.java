// 6. Character Frequency
// A text analyzer needs to determine how many times a specific character appears in a given string.
// Input:
// TCSNQT
// T
// Output:
// 2

import java.util.Scanner;
public class Q6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the string: ");
        String input = sc.nextLine();
        System.out.print("Enter the character to count: ");
        char character = sc.nextLine().charAt(0);
        int frequency = countCharacterFrequency(input, character);
        System.out.println("Frequency of '" + character + "': " + frequency);
        sc.close();
    }

    public static int countCharacterFrequency(String str, char ch) {    
        int count = 0;    
        for (int i = 0; i < str.length(); i++) {    
            if (str.charAt(i) == ch) {    
                count++;    
            }    
        }    
        return count;    
    }
}
