// 1. Find the Second Largest Number
// A company stores the sales records of its employees in an array. Your task is to identify the
// employee with the second-highest sales figure.
// Input:
// 5
// 10 20 30 40 50
// Output:
// 40

import java.util.*;
public class Q1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of employees:");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the sales figures:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            if (arr[i] > largest) {
                secondLargest = largest;
                largest = arr[i];
            } else if (arr[i] > secondLargest && arr[i] != largest) {
                secondLargest = arr[i];
            }
        }
        System.out.println(secondLargest);
        sc.close();
    }
}