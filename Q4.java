// 4. Check Palindrome
// A security system accepts only special access codes that remain the same when read from left to
// right and right to left.
// Input:
// MADAM
// Output:
// // Palindrome

import java.util.Scanner;

public class Q4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the access code:");
        String code = sc.nextLine();
        
        if (isPalindrome(code)) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not a Palindrome");
        }
        
        sc.close();
    }

    private static boolean isPalindrome(String str) {
        int left = 0;
        int right = str.length() - 1;

        while (left < right) {
            if (str.charAt(left) != str.charAt(right)) {
                return false; 
            }
            left++;
            right--;
        }
        
        return true; 
    }
}