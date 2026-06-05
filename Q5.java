// 5. Find Missing Number
// A warehouse stores product IDs numbered from 1 to N. Due to a system error, one product ID is
// missing from the database.
// Input:
// 5
// 1 2 4 5
// Output:
// 3

import java.util.Scanner;
public class Q5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the total number of product IDs : ");
        int n = sc.nextInt();
        int[] arr = new int[n - 1];
        System.out.println("Enter the product IDs:");
        for (int i = 0; i < n - 1; i++) {
            arr[i] = sc.nextInt();
        }
        int missingNumber = findMissingNumber(arr, n);
        System.out.println("Missing product ID: " + missingNumber);
        sc.close();
    }

    private static int findMissingNumber(int[] arr, int n) {
        int totalSum = n * (n + 1) / 2; 
        int arraySum = 0;
        for (int num : arr) {
            arraySum += num;
        }
        return totalSum - arraySum; 
    }
}
