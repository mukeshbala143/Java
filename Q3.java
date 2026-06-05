// 3. Reverse a String
// A company encrypts its employee IDs by reversing them. Given a string, write a program to
// generate its encrypted form.
// Input:
// TCSNQT
// Output:
// TQNSCT

import java.util.Scanner;
public class Q3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the string to encrypt: ");
        String input = sc.nextLine();
        String encrypted = reverseString(input);
        System.out.println("Encrypted string: " + encrypted);
        sc.close();
    }

    private static String reverseString(String str) {
        StringBuilder reversed = new StringBuilder(str);
        return reversed.reverse().toString();
    }
}